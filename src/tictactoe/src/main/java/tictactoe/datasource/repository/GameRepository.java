package tictactoe.datasource.repository;


import org.springframework.data.repository.CrudRepository;
import tictactoe.datasource.model.GameSessionEntity;
import tictactoe.domain.model.GameSession;
import tictactoe.domain.model.GameState;

import java.util.List;
import java.util.UUID;

public interface GameRepository extends CrudRepository<GameSessionEntity, UUID> {
    List<GameSessionEntity> findByGameState(GameState gameState);
}
