package com.example.mvp_cine.infrastructure.adapters;

import com.example.mvp_cine.domain.entities.Usuario;
import com.example.mvp_cine.domain.ports.UsuarioPort;
import com.example.mvp_cine.domain.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UsuarioJpaAdapter implements UsuarioPort {

    private final UsuarioRepository usuarioRepository;

    @Override
    public Optional<Usuario> findById(Long id) {
        return usuarioRepository.findById(id);
    }
}
