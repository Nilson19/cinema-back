package com.example.mvp_cine.domain.ports;

import io.jsonwebtoken.Claims;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Map;
import java.util.function.Function;

public interface TokenProvider {

    String generarToken(Map<String, Object> extraClaims, UserDetails userDetails);

    String generarToken(UserDetails userDetails);

    <T> T extraerClaim(String token, Function<Claims, T> claimsResolver);

    String extraerUsername(String token);

    boolean validarToken(String token, UserDetails userDetails);

}
