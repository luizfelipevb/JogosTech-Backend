
package com.example.jogostech.service;

import com.example.jogostech.dto.game.GameRequest;
import com.example.jogostech.dto.game.GameResponse;
import com.example.jogostech.model.Categoria;
import com.example.jogostech.model.Game;
import com.example.jogostech.repository.GameRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final CategoriaService categoriaService;

    public GameService(
            GameRepository gameRepository,
            CategoriaService categoriaService
    ) {
        this.gameRepository = gameRepository;
        this.categoriaService = categoriaService;
    }

    public GameResponse cadastrar(GameRequest request) {
        Categoria categoria =
                categoriaService.buscarCategoria(request.categoriaId());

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

    // CONSULTA DINAMICA COM MULTIPLOS FILTROS
    public List<GameResponse> filtrar(
            String nome,
            String plataforma,
            Long categoriaId,
            Integer ano,
            Double preco,
            Double precoMin,
            Double precoMax
    ) {

        // Começa com uma consulta sem restrições
        Specification<Game> especificacao =
                (root, query, criteriaBuilder) ->
                        criteriaBuilder.conjunction();

        // Filtro pelo nome
        if (nome != null && !nome.isBlank()) {
            especificacao = especificacao.and(
                    (root, query, cb) ->
                            cb.like(
                                    cb.lower(root.get("nome")),
                                    "%" + nome.toLowerCase() + "%"
                            )
            );
        }

        // Filtro pela plataforma
        if (plataforma != null && !plataforma.isBlank()) {
            especificacao = especificacao.and(
                    (root, query, cb) ->
                            cb.like(
                                    cb.lower(root.get("plataforma")),
                                    "%" + plataforma.toLowerCase() + "%"
                            )
            );
        }

        // Filtro pelo ID da categoria
        if (categoriaId != null) {
            especificacao = especificacao.and(
                    (root, query, cb) ->
                            cb.equal(
                                    root.get("categoria").get("id"),
                                    categoriaId
                            )
            );
        }

        // Filtro pelo ano exato
        if (ano != null) {
            especificacao = especificacao.and(
                    (root, query, cb) ->
                            cb.equal(root.get("ano"), ano)
            );
        }

        // Filtro pelo preço exato
        if (preco != null) {
            especificacao = especificacao.and(
                    (root, query, cb) ->
                            cb.equal(root.get("preco"), preco)
            );
        }

        // Filtro pelo preço mínimo
        if (precoMin != null) {
            especificacao = especificacao.and(
                    (root, query, cb) ->
                            cb.greaterThanOrEqualTo(
                                    root.<Double>get("preco"),
                                    precoMin
                            )
            );
        }

        // Filtro pelo preço máximo
        if (precoMax != null) {
            especificacao = especificacao.and(
                    (root, query, cb) ->
                            cb.lessThanOrEqualTo(
                                    root.<Double>get("preco"),
                                    precoMax
                            )
            );
        }

        // Executa todos os filtros informados em conjunto
        return gameRepository.findAll(especificacao)
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    public GameResponse buscarPorId(Long id) {
        Game game = buscarGame(id);
        return converterParaResponse(game);
    }

    public Game buscarGame(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Jogo não encontrado"));
    }

    public GameResponse atualizar(Long id, GameRequest request) {
        Game game = buscarGame(id);

        Categoria categoria =
                categoriaService.buscarCategoria(request.categoriaId());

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