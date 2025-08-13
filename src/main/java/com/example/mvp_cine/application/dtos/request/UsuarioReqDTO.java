package com.example.mvp_cine.application.dtos.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioReqDTO implements Serializable {
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String password;
    private String tipo; // "cliente" o "administrador"
}
