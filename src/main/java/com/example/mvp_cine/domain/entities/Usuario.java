package com.example.mvp_cine.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@Entity(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario implements Serializable, UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido;

    @Column(unique = true, nullable = false)
    private String email;

    private String telefono;

    @Column(nullable = false)
    private String estado;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String tipo;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Compra> compras;

    // Métodos UserDetails obligatorios:

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Aquí defines roles si tienes, si no regresa vacío
        return List.of();
    }

    @Override
    public String getUsername() {
        return this.email; // Usamos email como username
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // o tu lógica
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // o tu lógica
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // o tu lógica
    }

    @Override
    public boolean isEnabled() {
        return "activo".equalsIgnoreCase(this.estado);
    }
}
