package com.example.mvp_cine.domain.ports;

import com.example.mvp_cine.domain.entities.Usuario;

import java.util.Optional;

public interface UsuarioPort {
    Optional<Usuario> findById(Long id);
}
