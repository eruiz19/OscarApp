package com.oscarapp.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "voto", uniqueConstraints = {
    @UniqueConstraint(name = "uk_voto_usuario", columnNames = "id_usuario")
})
public class Voto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_filme", nullable = false)
    private String filmeId;

    @Column(name = "id_diretor", nullable = false)
    private String diretorId;

    @Column(name = "data_voto", nullable = false)
    private LocalDateTime dataHoraVoto;

    @OneToOne
    @JoinColumn(name = "id_usuario", nullable = false, unique = true)
    private Usuario usuario;

    public Voto() { }

    public void setId(Long i) {
        this.id = i;
    }

    public void setFilmeId(String f) {
        this.filmeId = f;
    }

    public void setDiretorId(String d) {
        this.diretorId = d;
    }

    public void setDataHoraVoto(LocalDateTime dHV) {
        this.dataHoraVoto = dHV;
    }

    public void setUsuario(Usuario u) {
        this.usuario = u;
    }

    public Long getId() {
        return id;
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

    public Usuario getUsuario() {
        return usuario;
    }
}
