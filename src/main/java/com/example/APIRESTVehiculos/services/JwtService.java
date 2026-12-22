package com.example.APIRESTVehiculos.services;

import io.jsonwebtoken.Jwts;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;


@Service
public class JwtService {

    private final SecretKey secretKey;

    public JwtService(){
        this.secretKey = Jwts.SIG.HS256.key().build();
    }

    public String generateToken(Authentication authentication){
        List<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(authority -> authority.startsWith("ROLE_"))
                .toList();

        return Jwts.builder()
                .subject(authentication.getName())
                .issuer("gestion-taller-api")
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 86400000))
                .claim("roles", roles)
                .signWith(secretKey)
                .compact();
    }

    public SecretKey getSecretKey(){
        return secretKey;
    }
}
