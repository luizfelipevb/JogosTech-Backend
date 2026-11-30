
package com.example.jogostech.controller;

import com.example.jogostech.dto.game.GameRequest;
import com.example.jogostech.dto.game.GameResponse;
import com.example.jogostech.service.GameService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jogos")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameResponse cadastrar(
            @Valid @RequestBody GameRequest request
    ) {
        return gameService.cadastrar(request);
    }

    // LISTAGEM E FILTROS
    @GetMapping
    public List<GameResponse> listar(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String plataforma,
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) Integer ano,
            @RequestParam(required = false) Double preco,
            @RequestParam(required = false) Double precoMin,
            @RequestParam(required = false) Double precoMax
    ) {
        return gameService.filtrar(
                nome,
                plataforma,
                categoriaId,
                ano,
                preco,
                precoMin,
                precoMax
        );
    }

    @GetMapping("/{id}")
    public GameResponse buscarPorId(@PathVariable Long id) {
        return gameService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public GameResponse atualizar(
            @PathVariable Long id,
            @Valid @RequestBody GameRequest request
    ) {
        return gameService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        gameService.excluir(id);
    }
}