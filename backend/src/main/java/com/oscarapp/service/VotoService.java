package com.oscarapp.service;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.oscarapp.repository.SessaoRepository;
import com.oscarapp.repository.VotoRepository;
import com.oscarapp.dto.VotoResponseDTO;
import com.oscarapp.entity.Sessao;
import com.oscarapp.entity.Voto;

import jakarta.transaction.Transactional;

@Service 
public class VotoService {
    
    private final SessaoRepository sessao;
    private final VotoRepository repository;

    public VotoService(SessaoRepository s, VotoRepository r) {
        this.sessao = s;
        this.repository = r;
    }

    @Transactional
    public Voto votar(String filmeId, String diretorId, Integer token) {

        // Valida la sessão do usuário
        Sessao sessaoUsuario = sessao.findByTokenAndAtivaTrue(token)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token inválido ou sessão inativa"));

        // Recupera o ID do usuário a partir da sessão
        Long usuarioId = sessaoUsuario.getUsuario().getId();

        // Verifica se o usuário já votou
        if(repository.existsByUsuarioId(usuarioId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Usuário já votou");
        }

        // Cria um novo voto
        Voto voto = new Voto();
        voto.setUsuario(sessaoUsuario.getUsuario());
        voto.setFilmeId(filmeId);
        voto.setDiretorId(diretorId);
        voto.setDataHoraVoto(LocalDateTime.now());

        // Salva o voto no banco de dados
        return repository.save(voto);
    }


    public VotoResponseDTO consultarVoto(Integer token) {

        // Valida a sessão do usuário
        Sessao sessaoUsuario = sessao.findByTokenAndAtivaTrue(token)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Token inválido ou sessão inativa"
            ));

        // Recupera o ID do usuário a partir da sessão
        Long usuarioId = sessaoUsuario.getUsuario().getId();

        // Busca o voto do usuário
        Voto voto = repository.findByUsuarioId(usuarioId)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Nenhum voto registrado para este usuário"
            ));

        // Retorna os dados do voto
        return new VotoResponseDTO(
            voto.getFilmeId(),
            voto.getDiretorId(),
            voto.getDataHoraVoto()
        );
    }
}
