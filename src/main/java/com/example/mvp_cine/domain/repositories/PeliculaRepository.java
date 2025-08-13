package com.example.mvp_cine.domain.repositories;

import com.example.mvp_cine.domain.entities.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {
    @Modifying
    @Query("UPDATE peliculas c SET c.estado = :estado WHERE c.id = :id")
    void updateEstadoById(@Param("id") Long id, @Param("estado") String estado);

    @Query("SELECT p FROM peliculas p WHERE " +
            "(:titulo IS NULL OR p.titulo LIKE %:titulo%) AND " +
            "(:genero IS NULL OR p.genero LIKE %:genero%)")
    List<Pelicula> buscarPeliculas(@Param("titulo") String titulo,
                                   @Param("genero") String genero,
                                   @Param("estado") String estado
    );

}
