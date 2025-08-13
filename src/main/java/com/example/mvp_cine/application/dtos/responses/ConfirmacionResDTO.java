package com.example.mvp_cine.application.dtos.responses;

import com.example.mvp_cine.domain.entities.Entrada;
import com.example.mvp_cine.domain.entities.Usuario;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ConfirmacionResDTO {
    private Usuario usuario;
    private BigDecimal total;
    private List<Entrada> entradas;
    private String imagenUrl;
}
