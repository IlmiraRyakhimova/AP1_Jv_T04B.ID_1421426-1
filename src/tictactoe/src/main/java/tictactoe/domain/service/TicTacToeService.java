package tictactoe.domain.service;

import tictactoe.domain.model.Board;
import tictactoe.domain.model.GameSession;

import java.util.List;
import java.util.UUID;

public interface TicTacToeService {
    GameSession createGameWithComputer(UUID player1Id);
    GameSession createGameForPlayers(UUID player1Id);
    boolean isGameValid(UUID sessionId, Board newBoard, UUID playerId);
    GameSession makeMove(UUID sessionId, Board newBoard, UUID playerId);
    boolean isGameOver(UUID sessionId);
    boolean joinGame(UUID sessionId, UUID player2Id);
    List<GameSession> getAvailableGames();
    GameSession getGame(UUID sessionId);


}
