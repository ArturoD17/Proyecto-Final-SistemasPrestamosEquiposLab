package com.sistema.backend.controller;

import com.sistema.backend.dto.UsuarioLoginDTO;
import com.sistema.backend.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody UsuarioLoginDTO dto) {

        //  LOGIN SIMPLE 
        if ("admin".equals(dto.getUsuario()) &&
            "123".equals(dto.getClave())) {

            String token = JwtUtil.generateToken(dto.getUsuario());

            return Map.of("token", token);
        }

        throw new RuntimeException("Credenciales inválidas");
    }
}