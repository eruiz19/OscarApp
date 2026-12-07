package com.oscarapp.dto;

import jakarta.validation.constraints.NotBlank;


// Dados de entrada (login e senha) para a requisição de login
public class LoginRequestDTO {

    @NotBlank(message = "O campo login é obrigatório")
    private String login;

    @NotBlank(message = "O campo senha é obrigatório")
    private String senha;

    public LoginRequestDTO() {

    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }
    
}
