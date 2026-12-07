package com.oscarapp.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class VotoRequestDTO {
    
    @NotBlank(message = "O campo filme não pode estar em branco.")
    private String filmeId;

    @NotBlank(message = "O campo diretor não pode estar em branco.")
    private String diretorId;

    @NotNull(message = "O token é obrigatório.")
    @Min(value = 0, message = "O token deve ser no mínimo 0.")
    @Max(value = 100, message = "O token deve ser no máximo 100.")
    private Integer token;

    public VotoRequestDTO() { }

    public String getFilmeId() {
        return filmeId;
    }

    public void setFilmeId(String filme) {
        this.filmeId = filme;
    }

    public String getDiretorId() {
        return diretorId;
    }

    public void setDiretorId(String diretor) {
        this.diretorId = diretor;
    }

    public Integer getToken() {
        return token;
    }

    public void setToken(Integer token) {
        this.token = token;
    }

}
