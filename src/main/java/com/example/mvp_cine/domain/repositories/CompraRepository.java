package com.example.mvp_cine.domain.repositories;

import com.example.mvp_cine.application.dtos.responses.CompraDetailDTO;
import com.example.mvp_cine.domain.entities.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CompraRepository extends JpaRepository<Compra, Long> {
    @Query("""
    SELECT new com.example.mvp_cine.application.dtos.responses.CompraDetailDTO(
        c.usuario.id,
        c.usuario.nombre,
        c.usuario.apellido,
        e.pelicula.titulo,
        e.silla,
        e.precioUnitario,
        c.total,
        c.fechaCompra
    )
    FROM compras c
    JOIN c.entradas e
    WHERE c.usuario.id = :idUsuario
""")
    List<CompraDetailDTO> findComprasByCliente(@Param("idUsuario") Long idUsuario);


}
