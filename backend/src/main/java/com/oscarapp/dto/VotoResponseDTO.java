package com.oscarapp.dto;

import java.time.LocalDateTime;

public class VotoResponseDTO {
    
    private String filmeId;
    private String diretorId;
    private LocalDateTime dataHoraVoto;

    public VotoResponseDTO() { }

    public VotoResponseDTO(String filme, String diretor, LocalDateTime dataHoraVoto) {
        this.filmeId = filme;
        this.diretorId = diretor;
        this.dataHoraVoto = dataHoraVoto;
    }

    public String getFilmeId() {
        return filmeId;
    }

    public String getDiretorId() {
        return diretorId;
    }

    public LocalDateTime getDataHoraVoto() {
        return dataHoraVoto;
    }
    
}
