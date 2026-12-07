package com.oscarapp.dto;

// Dados de saída (mensagem e token) para a resposta de login (caso de sucesso)
public class LoginResponseDTO {
    
    private String mensagem;

    private Integer token;

    public LoginResponseDTO(String m, Integer t) {
        this.mensagem = m;
        this.token = t;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String m) {
        this.mensagem = m;
    }

    public Integer getToken() {
        return token;
    }

    public void setToken(Integer t) {
        this.token = t;
    }
}
