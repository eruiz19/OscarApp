package com.oscarapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oscarapp.service.AuthService;

import com.oscarapp.dto.LoginRequestDTO;
import com.oscarapp.dto.LoginResponseDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    private final AuthService service;

    public AuthController(AuthService s) {
        this.service = s;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO req) {
        LoginResponseDTO res = service.login(req);

        return ResponseEntity.ok(res);
    }

    @GetMapping("/validar/{token}")
    public ResponseEntity<Boolean> validarToken(@PathVariable("token") Integer t) {
        Boolean tokenValido = service.validacaoTokenSessao(t);

        return ResponseEntity.ok(tokenValido);
    }

    @PostMapping("/logout/{token}")
    public ResponseEntity<Boolean> logout(@PathVariable("token") Integer t) {

        Boolean sessaoEncerrada = service.logout(t);

        return ResponseEntity.ok(sessaoEncerrada);
    }
}
