package com.example.mvp_cine.infrastructure.controllers;

import com.example.mvp_cine.application.dtos.request.EstadoReqDTO;
import com.example.mvp_cine.application.dtos.request.PeliculaReqDTO;
import com.example.mvp_cine.application.dtos.responses.ApiResponse;
import com.example.mvp_cine.application.dtos.responses.PeliculaResDTO;
import com.example.mvp_cine.application.services.PeliculaService;
import com.example.mvp_cine.domain.entities.Pelicula;
import com.example.mvp_cine.domain.ports.StorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/peliculas")
@RequiredArgsConstructor
@Slf4j
public class PeliculaController {

    private final PeliculaService peliculaService;
    private final ModelMapper modelMapper;
    private final StorageService storageService;


    @PostMapping
    public ResponseEntity<ApiResponse<PeliculaResDTO>> registrarPelicula(
            @Validated @RequestPart("pelicula") PeliculaReqDTO peliculaReqDTO,
            @RequestPart("imagen") MultipartFile imagen) {

        log.info("Registrando película: {}", peliculaReqDTO.getTitulo());
        // Convertir DTO a entidad
        Pelicula pelicula = modelMapper.map(peliculaReqDTO, Pelicula.class);


        // Persistir la película
        PeliculaResDTO peliculaRes = peliculaService.registrarPelicula(pelicula, imagen);

        ApiResponse<PeliculaResDTO> response = new ApiResponse<>(HttpStatus.CREATED.value(), peliculaRes,
                "Película registrada exitosamente");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<java.util.List<PeliculaResDTO>>> listarPeliculas(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String genero,
            @RequestParam(required = false, defaultValue = "activa") String estado
            ) {
        java.util.List<PeliculaResDTO> peliculas = peliculaService.listarPeliculas(titulo, genero, estado);
        ApiResponse<java.util.List<PeliculaResDTO>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                peliculas,
                "Lista de películas obtenida exitosamente"
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<ApiResponse<String>> actualizarEstadoPelicula(
            @PathVariable Long id,
            @RequestBody EstadoReqDTO dto) {
        log.info("estado: {}", dto.getEstado());
        peliculaService.actualizarEstadoPelicula(id, dto.getEstado());
        ApiResponse<String> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Estado de la película actualizado exitosamente",
                "Película con ID " + id + " ha sido actualizada a estado: " + dto.getEstado()
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
