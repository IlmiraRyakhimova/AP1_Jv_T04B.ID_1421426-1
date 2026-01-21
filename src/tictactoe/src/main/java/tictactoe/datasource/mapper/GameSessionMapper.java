package tictactoe.datasource.mapper;

import tictactoe.datasource.model.GameSessionEntity;
import tictactoe.domain.model.GameSession;

public class GameSessionMapper {

    private final BoardMapper boardMapper;

    public GameSessionMapper(BoardMapper boardMapper) {
        this.boardMapper = boardMapper;
    }

    public GameSession toDomain(GameSessionEntity entity) {
        return new GameSession(
                entity.getGameSessionId(),
                boardMapper.toDomain(entity.getBoard()),
                entity.getPlayer1Id(),
                entity.getPlayer2Id(),
                entity.getPlayerTurnId(),
                entity.getWinnerId(),
                entity.getGameState()
        );
    }

    public GameSessionEntity toEntity(GameSession gameSession) {
        return new GameSessionEntity(
                gameSession.getSessionId(),
                boardMapper.toEntity(gameSession.getBoard()),
                gameSession.getPlayer1Id(),
                gameSession.getPlayer2Id(),
                gameSession.getPlayerTurnId(),
                gameSession.getWinnerId(),
                gameSession.getGameState()
        );
    }
}
