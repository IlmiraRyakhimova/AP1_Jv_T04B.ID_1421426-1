package tictactoe.web.mapper;

import tictactoe.domain.model.GameSession;
import tictactoe.web.model.GameSessionDto;

public class GameSessionDtoMapper {
    private final BoardDtoMapper boardDtoMapper;

    public GameSessionDtoMapper(BoardDtoMapper boardDtoMapper) {
        this.boardDtoMapper = boardDtoMapper;
    }

    public GameSession toDomain(GameSessionDto gameSessionDto) {
        return new GameSession(
           (gameSessionDto.getSessionId()),
            boardDtoMapper.toDomain(gameSessionDto.getBoard()),
                gameSessionDto.getPlayer1Id(),
                gameSessionDto.getPlayer2Id(),
                gameSessionDto.getPlayerTurnId(),
                gameSessionDto.getWinnerId(),
                gameSessionDto.getGameState()
        );
    }

    public GameSessionDto toDto(GameSession gameSession) {
        return new GameSessionDto(
            gameSession.getSessionId(),
            boardDtoMapper.toDto(gameSession.getBoard()),
            gameSession.getPlayer1Id(),
            gameSession.getPlayer2Id(),
            gameSession.getPlayerTurnId(),
            gameSession.getWinnerId(),
            gameSession.getGameState()
        );
    }
}
