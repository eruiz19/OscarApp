package com.oscarapp.service;

import org.springframework.stereotype.Service;

import com.oscarapp.dto.LoginRequestDTO;
import com.oscarapp.entity.Usuario;
import com.oscarapp.repository.UsuarioRepository;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.web.server.ResponseStatusException;

@Service 
public class UsuarioService {
    
    private final UsuarioRepository uS;
    private final BCryptPasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repository) {
        this.uS = repository;
        this.encoder = new BCryptPasswordEncoder();
    }

    public Usuario registrar(LoginRequestDTO dto) {

        String login = dto.getLogin();
        String senha = dto.getSenha();

        if (uS.existsByLogin(login)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Login já existe");
        }

        Usuario u = new Usuario();
        u.setLogin(login);
        u.setSenha(encoder.encode(senha));

        return uS.save(u);
    }
}
