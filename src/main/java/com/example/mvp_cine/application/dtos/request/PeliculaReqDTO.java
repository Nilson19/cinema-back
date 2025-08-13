package com.example.mvp_cine.application.dtos.request;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PeliculaReqDTO {
    private String titulo;
    private String descripcion;
    private LocalDate fechaEstreno;
    private Integer duracion;
    private String genero;
    private BigDecimal precio;
}
