package com.example.mvp_cine.infrastructure.controllers;

import com.example.mvp_cine.application.dtos.request.CompraReqDTO;
import com.example.mvp_cine.application.dtos.responses.ApiResponse;
import com.example.mvp_cine.application.dtos.responses.CompraDetailDTO;
import com.example.mvp_cine.application.services.CompraService;
import com.example.mvp_cine.domain.entities.Compra;
import com.example.mvp_cine.domain.entities.Usuario;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compras")
@RequiredArgsConstructor
public class CompraController {
    private final CompraService compraService;
    private final ModelMapper modelMapper;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> realizarCompra(@Validated @RequestBody CompraReqDTO compraReqDTO, @AuthenticationPrincipal Usuario usuario) throws Exception {
        compraService.realizarCompra(compraReqDTO, usuario.getId());

        ApiResponse<Void> response = new ApiResponse<>(
                HttpStatus.CREATED.value(),
                null,
                "Compra realizada y correo enviado exitosamente"
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/by-usuario")
    public ResponseEntity<ApiResponse<List<CompraDetailDTO>>> obtenerComprasPorUsuario(@AuthenticationPrincipal Usuario usuario) {
        List<CompraDetailDTO> compras = compraService.obtenerEntradasPorUsuario(usuario.getId());
        ApiResponse<List<CompraDetailDTO>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                compras,
                "Compras obtenidas exitosamente"
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
