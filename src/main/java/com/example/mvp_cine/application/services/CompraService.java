package com.example.mvp_cine.application.services;

import com.example.mvp_cine.application.dtos.request.CompraReqDTO;
import com.example.mvp_cine.application.dtos.responses.CompraDetailDTO;
import com.example.mvp_cine.application.dtos.responses.ConfirmacionResDTO;
import com.example.mvp_cine.application.dtos.responses.EntradaResDTO;
import com.example.mvp_cine.domain.entities.Usuario;
import com.example.mvp_cine.domain.entities.Compra;
import com.example.mvp_cine.domain.entities.Pelicula;
import com.example.mvp_cine.domain.ports.UsuarioPort;
import com.example.mvp_cine.domain.ports.EntradaPort;
import com.example.mvp_cine.domain.ports.PeliculaPort;
import com.example.mvp_cine.domain.ports.StorageService;
import com.example.mvp_cine.domain.repositories.CompraRepository;
import com.example.mvp_cine.infrastructure.mailing.EmailService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompraService {
    private final CompraRepository compraRepository;
    private final UsuarioPort usuarioPort;
    private final PeliculaPort peliculaPort;
    private final EntradaPort entradaPort;
    private final ModelMapper modelMapper;
    private final EmailService emailService;
    private final StorageService storageService;

    @Transactional
    public void realizarCompra(CompraReqDTO compraReqDTO, Long userId) throws Exception {
        // Convertir DTO a entidad
        Compra compra = modelMapper.map(compraReqDTO, Compra.class);


        Usuario usuario = usuarioPort.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        Pelicula pelicula = peliculaPort.findById(compraReqDTO.getEntradas().getFirst().getIdPelicula())
                .orElseThrow(() -> new IllegalArgumentException("Película no encontrada"));

        // Guardar la compra en la base de datos
        compra.setUsuario(usuario);
        compra.setId(null);
        compra.getEntradas().forEach(entrada -> {
            entrada.setId(null);
            entrada.setCompra(compra);
            entrada.setPelicula(pelicula);
        });
        compraRepository.save(compra);

        // Asignar la película a las entradas
        compra.getEntradas().forEach(entradaPort::save);

        // Obtener URL firmada para la imagen principal
        String urlImagenFirmada = null;
        try {
            urlImagenFirmada = storageService.getSignedUrl(pelicula.getUrlImagen(), 3600);
        } catch (Exception e) {
            urlImagenFirmada = pelicula.getUrlImagen(); // fallback
        }

        ConfirmacionResDTO confirmacionResDTO = new ConfirmacionResDTO();
        confirmacionResDTO.setUsuario(usuario);
        confirmacionResDTO.setTotal(compra.getTotal());
        confirmacionResDTO.setEntradas(compra.getEntradas());
        confirmacionResDTO.setImagenUrl(urlImagenFirmada);

        emailService.enviarConfirmacionCompra(confirmacionResDTO);
    }

    public List<CompraDetailDTO> obtenerEntradasPorUsuario(Long userId) {
        List<CompraDetailDTO> compras = compraRepository.findComprasByCliente(userId);
        return compras;
    }
}

