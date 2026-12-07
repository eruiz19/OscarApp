package com.oscarapp.entity;

import jakarta.persistence.*;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.time.LocalDateTime;

@Entity
@Table(name = "sessao")
public class Sessao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(0)
    @Max(100)
    @Column(nullable = false)
    private Integer token;

    @Column (nullable = false)
    private Boolean ativa = true;

    @Column(name = "criada_em", nullable = false)
    private LocalDateTime dataHoraCriacao;

    @ManyToOne
    @JoinColumn (name = "id_usuario", nullable = false)
    private Usuario usuario;

    public Sessao() {

    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setToken(Integer token) {
        this.token = token;
    }

    public void setAtiva(Boolean ativa) {
        this.ativa = ativa;
    }

    public void setDataHoraCriacao(LocalDateTime dataHoraCriacao) {
        this.dataHoraCriacao = dataHoraCriacao;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Long getId() {
        return id;
    }

    public Integer getToken() {
        return token;
    }

    public Boolean getAtiva() {
        return ativa;
    }

    public LocalDateTime getDataHoraCriacao() {
        return dataHoraCriacao;
    }

    public Usuario getUsuario() {
        return usuario;
    }
}
