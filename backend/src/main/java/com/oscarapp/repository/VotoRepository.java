package com.oscarapp.repository;

import com.oscarapp.entity.Voto;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VotoRepository extends JpaRepository<Voto, Long> {
    
    Optional<Voto> findByUsuarioId(Long usuarioId);

    boolean existsByUsuarioId(Long usuarioId);
}
