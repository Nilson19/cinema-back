package com.example.mvp_cine.domain.repositories;

import com.example.mvp_cine.domain.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    @Modifying
    @Query("UPDATE usuarios c SET c.estado = :estado WHERE c.id = :id")
    void updateEstadoById(@Param("id") Long id, @Param("estado") String estado);

    Optional<Usuario> findByEmail(String email);
    Optional<Usuario> findByTelefono(String telefono);
}
