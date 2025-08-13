package com.example.mvp_cine.application.dtos.responses;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CompraResDTO {
    private Long usuarioId;
    private LocalDateTime fechaCompra;
    private BigDecimal total;
    private String metodoPago;
}
