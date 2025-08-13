package com.example.mvp_cine.domain.ports;

import com.example.mvp_cine.domain.entities.Pelicula;

import java.util.Optional;

public interface PeliculaPort {
    Optional<Pelicula> findById(Long id);
}

