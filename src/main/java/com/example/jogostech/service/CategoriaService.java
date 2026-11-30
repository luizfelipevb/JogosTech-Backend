
package com.example.jogostech.service;

import com.example.jogostech.dto.categoria.CategoriaRequest;
import com.example.jogostech.dto.categoria.CategoriaResponse;
import com.example.jogostech.dto.game.GameResponse;
import com.example.jogostech.model.Categoria;
import com.example.jogostech.model.Game;
import com.example.jogostech.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public CategoriaResponse cadastrar(CategoriaRequest request) {
        Categoria categoria = new Categoria();
        categoria.setNome(request.nome());
        categoria.setDescricao(request.descricao());

        Categoria salva = categoriaRepository.save(categoria);

        return converterParaResponse(salva);
    }

    public List<CategoriaResponse> listar() {
        return categoriaRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    public CategoriaResponse buscarPorId(Long id) {
        Categoria categoria = buscarCategoria(id);
        return converterParaResponse(categoria);
    }

    public Categoria buscarCategoria(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }

    public CategoriaResponse atualizar(Long id, CategoriaRequest request) {
        Categoria categoria = buscarCategoria(id);

        categoria.setNome(request.nome());
        categoria.setDescricao(request.descricao());

        Categoria atualizada = categoriaRepository.save(categoria);

        return converterParaResponse(atualizada);
    }

    public void excluir(Long id) {
        Categoria categoria = buscarCategoria(id);
        categoriaRepository.delete(categoria);
    }

    public List<GameResponse> listarJogosPorCategoria(Long id) {
        Categoria categoria = buscarCategoria(id);

        return categoria.getJogos()
                .stream()
                .map(this::converterJogoParaResponse)
                .toList();
    }

    private CategoriaResponse converterParaResponse(Categoria categoria) {
        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNome(),
                categoria.getDescricao()
        );
    }

    private GameResponse converterJogoParaResponse(Game game) {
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
