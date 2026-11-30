package com.example.jogostech.dto.game;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record GameRequest(

        @NotBlank(message = "O nome do jogo é obrigatório")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
        String nome,

        @NotBlank(message = "A plataforma é obrigatória")
        @Size(max = 50, message = "A plataforma deve ter no máximo 50 caracteres")
        String plataforma,

        @NotNull(message = "O ano é obrigatório")
        @Positive(message = "O ano deve ser positivo")
        Integer ano,

        @NotNull(message = "O preço é obrigatório")
        @PositiveOrZero(message = "O preço não pode ser negativo")
        Double preco,

        @NotNull(message = "A categoria é obrigatória")
        @Positive(message = "O ID da categoria deve ser positivo")
        Long categoriaId
) {
}