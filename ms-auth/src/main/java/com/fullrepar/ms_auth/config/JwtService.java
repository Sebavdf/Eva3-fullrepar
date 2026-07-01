package com.fullrepar.ms_auth.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

@Service // Le dice a Spring que esta clase es un componente de lógica de negocio
public class JwtService {

    // Inyecta la clave secreta desde la estructura correcta del application.yml
    @Value("${application.jwt.secret}")
    private String secretKey;

    // Definimos un tiempo de expiración por defecto directamente en milisegundos (1 hora)
    // para evitar fallos si no se inyecta desde el .yml
    private final long expirationTime = 3600000;

    /**
     * Método encargado de construir, firmar y generar el Token JWT usando JJWT (Compatible con el BFF)
     */
    public String generateToken(String username, Long userId, String role) {
        // Generamos la llave criptográfica basándonos en los bytes de nuestro string secreto compartido
        SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .subject(String.valueOf(userId)) // El identificador principal (Subject) será el ID (Clave para ms-sale)
                .claims(Map.of(
                        "username", username, // Pasamos el nombre de usuario dentro del payload
                        "role", role          // Inyecta el rol en singular para el control perimetral del BFF
                ))
                .issuedAt(new Date()) // Fecha de creación del token
                .expiration(new Date(System.currentTimeMillis() + expirationTime)) // Fecha de vencimiento
                .signWith(key) // Firma digitalmente el token con la clave criptográfica secreta
                .compact(); // Compacta el resultado en la cadena de texto estándar separada por puntos
    }
}