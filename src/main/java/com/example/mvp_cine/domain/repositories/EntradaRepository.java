package com.example.mvp_cine.domain.repositories;

import com.example.mvp_cine.domain.entities.Entrada;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntradaRepository extends JpaRepository<Entrada, Long> {
}
