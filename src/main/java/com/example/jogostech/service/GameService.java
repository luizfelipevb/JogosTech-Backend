
package com.example.jogostech.service;

import com.example.jogostech.dto.game.GameRequest;
import com.example.jogostech.dto.game.GameResponse;
import com.example.jogostech.model.Categoria;
import com.example.jogostech.model.Game;
import com.example.jogostech.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final CategoriaService categoriaService;

    public GameService(GameRepository gameRepository, CategoriaService categoriaService) {
        this.gameRepository = gameRepository;
        this.categoriaService = categoriaService;
    }

    public GameResponse cadastrar(GameRequest request) {
        Categoria categoria = categoriaService.buscarCategoria(request.categoriaId());

        Game game = new Game();
        game.setNome(request.nome());
        game.setPlataforma(request.plataforma());
        game.setAno(request.ano());
        game.setPreco(request.preco());
        game.setCategoria(categoria);

        Game salvo = gameRepository.save(game);

        return converterParaResponse(salvo);
    }

    public List<GameResponse> listar() {
        return gameRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    public List<GameResponse> filtrar(String nome, String plataforma) {

        boolean nomeInformado = nome != null && !nome.isBlank();
        boolean plataformaInformada = plataforma != null && !plataforma.isBlank();

        if (nomeInformado && plataformaInformada) {
            return gameRepository
                    .findByNomeContainingIgnoreCaseAndPlataformaContainingIgnoreCase(
                            nome, plataforma
                    )
                    .stream()
                    .map(this::converterParaResponse)
                    .toList();
        }

        if (nomeInformado) {
            return gameRepository.findByNomeContainingIgnoreCase(nome)
                    .stream()
                    .map(this::converterParaResponse)
                    .toList();
        }

        if (plataformaInformada) {
            return gameRepository.findByPlataformaContainingIgnoreCase(plataforma)
                    .stream()
                    .map(this::converterParaResponse)
                    .toList();
        }

        return listar();
    }

    public GameResponse buscarPorId(Long id) {
        Game game = buscarGame(id);
        return converterParaResponse(game);
    }

    public Game buscarGame(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jogo não encontrado"));
    }

    public GameResponse atualizar(Long id, GameRequest request) {
        Game game = buscarGame(id);
        Categoria categoria = categoriaService.buscarCategoria(request.categoriaId());

        game.setNome(request.nome());
        game.setPlataforma(request.plataforma());
        game.setAno(request.ano());
        game.setPreco(request.preco());
        game.setCategoria(categoria);

        Game atualizado = gameRepository.save(game);

        return converterParaResponse(atualizado);
    }

    public void excluir(Long id) {
        Game game = buscarGame(id);
        gameRepository.delete(game);
    }

    private GameResponse converterParaResponse(Game game) {
        return new GameResponse(
                game.getId(),
                game.getNome(),
                game.getPlataforma(),
                game.getAno(),
                game.getPreco(),
                game.getCategoria().getId(),
                game.getCategoria().getNome()
        );
    }
}