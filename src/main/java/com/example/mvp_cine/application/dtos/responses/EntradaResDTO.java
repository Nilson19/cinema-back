package com.example.mvp_cine.application.dtos.responses;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class EntradaResDTO {
    private Long idPelicula;
    private String silla;
    private BigDecimal precioUnitario;
}
