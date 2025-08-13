package com.example.mvp_cine.application.dtos.responses;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PeliculaResDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String urlImagen;
    private LocalDate fechaEstreno;
    private Integer duracion;
    private String genero;
    private String estado;
    private BigDecimal precio;
}
