package com.example.jogostech.dto.game;

public record GameResponse(
        Long id,
        String nome,
        String plataforma,
        Integer ano,
        Double preco,
        Long categoriaId,
        String categoriaNome
) {
}