package com.example.mvp_cine.infrastructure.adapters;

import com.example.mvp_cine.domain.entities.Entrada;
import com.example.mvp_cine.domain.ports.EntradaPort;
import com.example.mvp_cine.domain.repositories.EntradaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EntradaJpaAdapter implements EntradaPort {
    private final EntradaRepository entradaRepository;

    @Override
    public Entrada save(Entrada entrada) {
        return entradaRepository.save(entrada);
    }
}
