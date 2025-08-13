package com.example.mvp_cine.application.dtos.responses;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class CompraDetailDTO {
    private Long usuarioId;
    private String nombre;
    private String apellido;
    private String pelicula;
    private String silla;
    private BigDecimal precioUnitario;
    private BigDecimal total;
    private LocalDateTime fechaCompra;

}
