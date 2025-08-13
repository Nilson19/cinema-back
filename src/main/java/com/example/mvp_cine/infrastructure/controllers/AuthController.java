package com.example.mvp_cine.infrastructure.controllers;

import com.example.mvp_cine.application.dtos.request.UsuarioAuthDTO;
import com.example.mvp_cine.application.dtos.request.UsuarioReqDTO;
import com.example.mvp_cine.application.dtos.responses.ApiResponse;
import com.example.mvp_cine.application.dtos.responses.UsuarioResDTO;
import com.example.mvp_cine.application.services.UsuarioService;
import com.example.mvp_cine.domain.entities.Usuario;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UsuarioService usuarioService;
    private final ModelMapper modelMapper;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UsuarioResDTO>> registrarUsuario(@Validated @RequestBody UsuarioReqDTO usuarioReqDTO) {
        System.out.println("Que esta pasando");
        usuarioReqDTO.setTipo("cliente");
        Usuario usuario = modelMapper.map(usuarioReqDTO, Usuario.class);
        UsuarioResDTO usuarioGuardado = usuarioService.registrarUsuario(usuario);
        ApiResponse<UsuarioResDTO> respuesta = new ApiResponse<>(
                HttpStatus.CREATED.value(),
                usuarioGuardado,
                "Usuario registrado exitosamente"
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UsuarioResDTO>> autenticarUsario(@Validated @RequestBody UsuarioAuthDTO usuarioAuthDTO) {
        UsuarioResDTO usuario = usuarioService.autenticarUsuario(usuarioAuthDTO);
        ApiResponse<UsuarioResDTO> respuesta = new ApiResponse<>(
                HttpStatus.OK.value(),
                usuario,
                "Usuario autenticado exitosamente"
        );
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }
}
