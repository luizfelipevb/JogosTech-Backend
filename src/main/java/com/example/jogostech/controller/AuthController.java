
package com.example.jogostech.controller;

import com.example.jogostech.dto.auth.CadastroRequest;
import com.example.jogostech.dto.auth.LoginRequest;
import com.example.jogostech.dto.auth.TokenResponse;
import com.example.jogostech.dto.auth.UsuarioResponse;
import com.example.jogostech.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/cadastro")
    public UsuarioResponse cadastrar(@RequestBody @Valid CadastroRequest request) {
        return authService.cadastrar(request);
    }

    @PostMapping("/login")
    public TokenResponse login(@RequestBody @Valid LoginRequest request) {
        return authService.login(request);
    }
}