package com.example.mvp_cine.application.services;

import com.example.mvp_cine.application.dtos.request.UsuarioAuthDTO;
import com.example.mvp_cine.application.dtos.responses.UsuarioResDTO;
import com.example.mvp_cine.domain.entities.Usuario;
import com.example.mvp_cine.domain.repositories.UsuarioRepository;
import com.example.mvp_cine.infrastructure.security.JwtService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;

    @Transactional
    public UsuarioResDTO registrarUsuario(Usuario usuario) {
        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            throw new DataIntegrityViolationException("El correo ya está registrado");
        }
        if (usuarioRepository.findByTelefono(usuario.getTelefono()).isPresent()) {
            throw new DataIntegrityViolationException("El teléfono ya está registrado");
        }

        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuario.setEstado("activo");
        Usuario usuarioCreado = usuarioRepository.save(usuario);
        String token = jwtService.generarToken(usuarioCreado);

        UsuarioResDTO usuarioResDTO = modelMapper.map(usuarioCreado, UsuarioResDTO.class);
        usuarioResDTO.setToken(token);

        return usuarioResDTO;
    }

    public UsuarioResDTO autenticarUsuario(UsuarioAuthDTO usuarioAuthDTO) {
        Usuario usuario = usuarioRepository.findByEmail(usuarioAuthDTO.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("Cliente no encontrado"));

        if (!passwordEncoder.matches(usuarioAuthDTO.getPassword(), usuario.getPassword())) {
            throw new BadCredentialsException("Contraseña incorrecta");
        }

        String token = jwtService.generarToken(usuario);
        UsuarioResDTO usuarioResDTO = modelMapper.map(usuario, UsuarioResDTO.class);
        usuarioResDTO.setToken(token);

        return usuarioResDTO;
    }

    public List<UsuarioResDTO> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(usuario -> modelMapper.map(usuario, UsuarioResDTO.class))
                .toList();
    }

    public Optional<UsuarioResDTO> obtenerUsuarioPorId(Long id) {
        return usuarioRepository.findById(id)
                .map(usuario -> modelMapper.map(usuario, UsuarioResDTO.class));
    }

    @Transactional
    public void actualizarEstadoUsuario(Long id, String estado) {
        usuarioRepository.updateEstadoById(id, estado);
    }
}
