package com.example.jogostech.dto.auth;

import com.example.jogostech.model.Perfil;

public record UsuarioResponse(
        Long id,
        String username,
        Perfil perfil
) {
}