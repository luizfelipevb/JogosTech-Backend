
package com.example.jogostech.repository;

import com.example.jogostech.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface GameRepository extends JpaRepository<Game, Long>,
        JpaSpecificationExecutor<Game> {
}