
package com.example.jogostech.repository;

import com.example.jogostech.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GameRepository extends JpaRepository<Game, Long> {

    List<Game> findByNomeContainingIgnoreCase(String nome);

    List<Game> findByPlataformaContainingIgnoreCase(String plataforma);

    List<Game> findByNomeContainingIgnoreCaseAndPlataformaContainingIgnoreCase(
            String nome,
            String plataforma
    );
}