package com.example.mvp_cine.application.services;

import com.example.mvp_cine.application.dtos.responses.PeliculaResDTO;
import com.example.mvp_cine.domain.entities.Pelicula;
import com.example.mvp_cine.domain.ports.StorageService;
import com.example.mvp_cine.domain.repositories.PeliculaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PeliculaService {
    private final PeliculaRepository peliculaRepository;
    private final ModelMapper modelMapper;
    private final StorageService storageService;

    @Transactional
    public PeliculaResDTO registrarPelicula(Pelicula pelicula, MultipartFile imagen) {
        if (imagen == null || imagen.isEmpty() || imagen.getOriginalFilename() == null) {
            throw new IllegalArgumentException("La imagen es obligatoria");
        }

        String filePath = "peliculas/" + imagen.getOriginalFilename();

        try {
            storageService.uploadImage(imagen, filePath);
        } catch (Exception e) {
            throw new RuntimeException("Error al subir la imagen a almacenamiento", e);
        }


        pelicula.setEstado("activa");
        pelicula.setUrlImagen(filePath);

        Pelicula peliculaCreada = peliculaRepository.save(pelicula);

        PeliculaResDTO dto = modelMapper.map(peliculaCreada, PeliculaResDTO.class);
        dto.setUrlImagen(generarUrlFirmada(peliculaCreada.getUrlImagen()));

        return dto;
    }

    private String generarUrlFirmada(String filePath) {
        if (filePath == null || filePath.isBlank()) return null;
        return storageService.getSignedUrl(filePath, 3600);
    }

    public List<PeliculaResDTO> listarPeliculas(String titulo, String genero, String estado) {
        List<Pelicula> peliculas = peliculaRepository.buscarPeliculas(titulo, genero, estado);

        return peliculas.stream()
                .map(pelicula -> {
                    PeliculaResDTO dto = modelMapper.map(pelicula, PeliculaResDTO.class);
                    dto.setUrlImagen(generarUrlFirmada(dto.getUrlImagen()));
                    return dto;
                })
                .toList();
    }

    @Transactional
    public void actualizarEstadoPelicula(Long id, String estado) {
        peliculaRepository.updateEstadoById(id, estado);
    }
}
