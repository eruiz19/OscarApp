package com.oscarapp.repository;

import com.oscarapp.entity.Sessao;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SessaoRepository extends JpaRepository<Sessao, Long> {
    
    Optional<Sessao> findByTokenAndAtivaTrue(Integer token);

    Optional<Sessao> findByUsuarioIdAndTokenAndAtivaTrue(Long usuarioId, Integer token);

    Boolean existsByTokenAndAtivaTrue(Integer token);

    Optional<Sessao> findByToken(Integer token);
    
}
