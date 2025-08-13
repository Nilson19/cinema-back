package com.example.mvp_cine.infrastructure.adapters;


import com.example.mvp_cine.domain.entities.Pelicula;
import com.example.mvp_cine.domain.ports.PeliculaPort;
import com.example.mvp_cine.domain.repositories.PeliculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PeliculaJpaAdapter implements PeliculaPort {

    private final PeliculaRepository peliculaRepository;

    @Override
    public Optional<Pelicula> findById(Long id) {
        return peliculaRepository.findById(id);
    }
}
