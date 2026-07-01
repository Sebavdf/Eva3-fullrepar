package com.fullrepar.ms_auth.controller;

import com.fullrepar.ms_auth.config.JwtService;
import com.fullrepar.ms_auth.dto.LoginRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController // Define que esta clase responderá peticiones REST en formato JSON
@RequestMapping("/api/v1/auth") // Ruta base del controlador según la matriz de rutas
public class AuthController {

    private final JwtService jwtService;

    // Inyección de dependencias mediante constructor
    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    /**
     * Endpoint para procesar el inicio de sesión
     */
    @PostMapping("/login") // Mapea peticiones POST a /api/v1/auth/login
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        // CORRECCIÓN: Al usar Records de Java 25, se accede directo sin el prefijo "get"
        String username = request.username();
        String password = request.password();

        // Simulación controlada de credenciales según requerimientos de la rúbrica
        if ("admin".equals(username) && "admin123".equals(password)) {
            // AJUSTE: Pasamos el ID 10L como segundo parámetro para cumplir con ms-sale
            String token = jwtService.generateToken(username, 10L, "ROLE_ADMIN");
            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "role", "ROLE_ADMIN",
                    "username", username
            ));
        } else if ("user".equals(username) && "user123".equals(password)) {
            // AJUSTE: Pasamos el ID 20L como segundo parámetro para cumplir con ms-sale
            String token = jwtService.generateToken(username, 20L, "ROLE_USER");
            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "role", "ROLE_USER",
                    "username", username
            ));
        }

        // Si las credenciales no coinciden, retorna un error 401 estructurado
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                "status", 401,
                "error", "Unauthorized",
                "message", "Credenciales incorrectas de simulación"
        ));
    }
}