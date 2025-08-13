package com.example.mvp_cine.domain.ports;

import com.example.mvp_cine.domain.entities.Entrada;

public interface EntradaPort {
    Entrada save(Entrada entrada);
}
