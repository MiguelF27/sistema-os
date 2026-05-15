package com.arquiteturasoftware.sistema_os.controller;

import com.arquiteturasoftware.sistema_os.dto.LoginRequest;
import com.arquiteturasoftware.sistema_os.model.entities.Usuario;
import com.arquiteturasoftware.sistema_os.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestBody LoginRequest request) {
        authService.login(request.getIdUsuario());
        return ResponseEntity.ok(authService.getUsuarioLogado());
    }
}