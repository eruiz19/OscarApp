package com.oscarapp.service;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.oscarapp.dto.LoginRequestDTO;
import com.oscarapp.dto.LoginResponseDTO;
import com.oscarapp.entity.Sessao;
import com.oscarapp.entity.Usuario;
import com.oscarapp.repository.SessaoRepository;
import com.oscarapp.repository.UsuarioRepository;

import java.security.SecureRandom;
import java.time.LocalDateTime;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


@Service
public class AuthService {
    
    private final UsuarioRepository repository;
    private final SessaoRepository sessaoRepository;
    private final BCryptPasswordEncoder encoder;

    private final SecureRandom secureRandom = new SecureRandom();

    public AuthService(UsuarioRepository repository, SessaoRepository sessaoRepository) {
        this.repository = repository;
        this.sessaoRepository = sessaoRepository;
        this.encoder = new BCryptPasswordEncoder();
    }

    public LoginResponseDTO login(LoginRequestDTO request) {

        Usuario usuario = repository.findByLogin(request.getLogin())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Login inválido"));

        if (!encoder.matches(request.getSenha(), usuario.getSenha())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Senha inválida");
        }

        Integer token = generateToken();

        Sessao sessao = new Sessao();
        sessao.setToken(token);
        sessao.setAtiva(true);
        sessao.setDataHoraCriacao(LocalDateTime.now());
        sessao.setUsuario(usuario);

        sessaoRepository.save(sessao);

        return new LoginResponseDTO("Login realizado com sucesso", token);

    }

    private Integer generateToken() {
        
        for (int i = 0; i < 101; i++) {

            int token = secureRandom.nextInt(101);

            if (!sessaoRepository.existsByTokenAndAtivaTrue(token)) {
                return token;
            }
        }

        throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Não há tokens disponíveis no momento. Tente novamente mais tarde.");
    }

    public Boolean validacaoTokenSessao(Integer token) {
        return sessaoRepository.existsByTokenAndAtivaTrue(token);
    }

    public Boolean logout(Integer token) {

        Optional<Sessao> optional = sessaoRepository.findByToken(token);

        if (optional.isEmpty()) {
            return false;
        }

        Sessao sessao = optional.get();

        if (!sessao.getAtiva()) {
            return false;
        }

        sessao.setAtiva(false);
        sessaoRepository.save(sessao);

        return true;
    }

}
