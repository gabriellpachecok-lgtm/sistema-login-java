package com.example.login.controller;

import com.example.login.model.Usuario;
import com.example.login.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    // Registrar novo usuário
    @PostMapping("/registrar")
    public ResponseEntity<String> registrar(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String senha = body.get("senha");
        usuarioService.registrar(email, senha);
        return ResponseEntity.ok("Usuário registrado com sucesso!");
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String senha = body.get("senha");

        Optional<Usuario> usuario = usuarioService.buscarPorEmail(email);

        if (usuario.isPresent()) {
            return ResponseEntity.ok("Login realizado com sucesso! Bem-vindo, " + email);
        } else {
            return ResponseEntity.status(401).body("Email ou senha inválidos!");
        }
    }
}