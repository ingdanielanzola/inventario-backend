package com.example.demo.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private final long EXPIRATION = 1000 * 60 * 60 * 10; // 10 horas

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)  // ← guarda el usuario dentro del token
                .setIssuedAt(new Date())  // ← fecha de creación
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))  // ← expira en 10 horas
                .signWith(key)  // ← firma el token con la llave secreta
                .compact();  // ← lo convierte en String
    }

    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}