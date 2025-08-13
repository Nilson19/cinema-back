package com.example.mvp_cine.domain.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity(name = "peliculas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pelicula implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descripcion;

    @Column(name = "imagen_url")
    private String urlImagen;

    @Column(name = "fecha_estreno")
    private LocalDate fechaEstreno;

    private Integer duracion;

    private String genero;

    private BigDecimal precio;

    @Column(nullable = false)
    private String estado;

    @OneToMany(mappedBy = "pelicula", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Entrada> entradas;
}
