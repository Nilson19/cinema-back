package com.example.mvp_cine.infrastructure.controllers;

import com.example.mvp_cine.application.dtos.request.EstadoReqDTO;
import com.example.mvp_cine.application.dtos.responses.ApiResponse;
import com.example.mvp_cine.application.dtos.responses.UsuarioResDTO;
import com.example.mvp_cine.application.services.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<ApiResponse<List<UsuarioResDTO>>> obtenerTodosLosUsuarios() {
        List<UsuarioResDTO> usuarios = usuarioService.listarUsuarios();
        ApiResponse<List<UsuarioResDTO>> respuesta = new ApiResponse<>(
                HttpStatus.OK.value(),
                usuarios,
                "Lista de usuarios obtenida exitosamente"
        );
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UsuarioResDTO>> obtenerUsuarioPorId(@PathVariable Long id) {
        Optional<UsuarioResDTO> usuario = usuarioService.obtenerUsuarioPorId(id);
        if (usuario.isEmpty()) {
            ApiResponse<UsuarioResDTO> respuesta = new ApiResponse<>(
                    HttpStatus.NOT_FOUND.value(),
                    null,
                    "Usuario no encontrado"
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(respuesta);
        }
        ApiResponse<UsuarioResDTO> respuesta = new ApiResponse<>(
                HttpStatus.OK.value(),
                usuario.get(),
                "Usario obtenido exitosamente"
        );
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<ApiResponse<String>> actualizarEstadoUsuario(@PathVariable Long id, @RequestBody EstadoReqDTO dto) {
        usuarioService.actualizarEstadoUsuario(id, dto.getEstado());
        ApiResponse<String> respuesta = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Estado del usuario actualizado exitosamente",
                "Usuario con ID " + id + " ha sido actualizado a estado: " + dto.getEstado()
        );
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }
}
