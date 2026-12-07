package com.oscarapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oscarapp.service.VotoService;

import org.springframework.http.ResponseEntity;

import com.oscarapp.dto.VotoRequestDTO;
import com.oscarapp.dto.VotoResponseDTO;
import com.oscarapp.entity.Voto;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/votos")
public class VotoController {
    
    private final VotoService votoService;

    public VotoController(VotoService vS) {
        this.votoService = vS;
    }

    @PostMapping("/confirmar")
    public ResponseEntity<String> confirmarVoto(@Valid @RequestBody VotoRequestDTO votoRequestDTO) {

        Voto v = votoService.votar(votoRequestDTO.getFilmeId(),
                votoRequestDTO.getDiretorId(), 
                votoRequestDTO.getToken());

        return ResponseEntity.ok("Voto registrado com sucesso! ID do voto: " + v.getId());

    }

    @GetMapping("/consultar/{token}")
    public ResponseEntity<VotoResponseDTO> consultarVoto(
        @PathVariable("token") Integer token) {

        VotoResponseDTO voto = votoService.consultarVoto(token);

        return ResponseEntity.ok(voto);

    }

}

