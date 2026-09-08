package com.jorge.georgej14.configuration.controller;

import com.jorge.georgej14.configuration.exception.JwtAuthenticationException;
import com.jorge.georgej14.configuration.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

/*
 *----------------------------------------
 *   Código de Aplicación:
 *   Código de Objeto:
 *   Descripción:
 *   Author Prog: Jorge Luis Choque Callizaya
 *----------------------------------------
 *   Fecha | Autor | Comentario
 *   08.09.2026 | Jorge Luis Choque Callizaya | Creación Inicial
 *----------------------------------------
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/token")
    public ResponseEntity<Map<String, Object>> generateToken() {
        try {
            String token = jwtService.generateToken();
            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("type", "Bearer");
            response.put("expires_in", "3600");
            response.put("application", "Venta de Juguetes");
            response.put("timestamp", System.currentTimeMillis());
            response.put("issuer", "georgej14-app");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            throw new JwtAuthenticationException("Error al generar el token JWT: " + e.getMessage());
        }
    }

    @GetMapping("/validate")
    public ResponseEntity<Map<String, Object>> validateToken(@RequestHeader("Authorization") String authorization) {
        try {
            String token = authorization.replace("Bearer ", "").trim();
            if (!jwtService.validateToken(token)) {
                throw new JwtAuthenticationException("Token JWT inválido o expirado");
            }
            Map<String, Object> response = new HashMap<>();
            response.put("valid", true);
            response.put("claims", jwtService.getClaims(token));
            response.put("client", jwtService.extractClient(token));
            return ResponseEntity.ok(response);
        } catch (JwtAuthenticationException e) {
            throw e;
        } catch (Exception e) {
            throw new JwtAuthenticationException("Error al validar el token: " + e.getMessage());
        }
    }
}
