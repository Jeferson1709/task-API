package com.example.taskapi.service;

import com.example.taskapi.security.UsuarioSistema;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JwtService {
    @Autowired private JwtEncoder jwtEncoder;
    @Autowired
    private JwtDecoder jwtDecoder;
    private int intervaloExpiracao = 60;
    public String gerarJwt(Authentication authentication) {
        UsuarioSistema usuario = (UsuarioSistema) authentication.getPrincipal();
        Instant now = Instant.now();
        Instant expiry = now.plus(intervaloExpiracao, ChronoUnit.MINUTES);

        List<String> permissoes = usuario.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("task-api")
                .issuedAt(now)
                .expiresAt(expiry)
                .subject(usuario.getUsername())
                .claim("name", usuario.getUsername())
//                .claim("roles", permissoes)
                .claim("scope", permissoes)
                .build();
        JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build();
        Jwt jwt = this.jwtEncoder.encode(JwtEncoderParameters.from(jwsHeader, claims));
        return jwt.getTokenValue();
    }

    public String getUsernameFromToken(String token) {
        Jwt jwt = jwtDecoder.decode(token);
        return jwt.getSubject();
    }
}