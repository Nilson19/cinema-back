package com.example.mvp_cine.application.dtos.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class EntradaReqDTO {
    private Long idPelicula;
    private String silla;
    private BigDecimal precioUnitario;
}
