package com.sistema.backend.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

public class JwtUtil {

    private static final String SECRET =
            "mi_clave_super_secreta_12345678901234567890";

    private static final Key KEY =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    // 🔥 NUEVO: para que el filtro pueda leer el token
    public static Key getKey() {
        return KEY;
    }

    // GENERAR TOKEN
    public static String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    // VALIDAR TOKEN
    public static boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(KEY)
                    .build()
                    .parseClaimsJws(token);

            return true;

        } catch (Exception e) {
            return false;
        }
    }
}