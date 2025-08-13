package com.example.mvp_cine.application.dtos.request;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class CompraReqDTO {
    private LocalDateTime fechaCompra;  // Usamos camelCase para Java
    private BigDecimal total;
    private String metodoPago;  // si quieres incluir el método de pago en el request
    private List<EntradaReqDTO> entradas;
}
