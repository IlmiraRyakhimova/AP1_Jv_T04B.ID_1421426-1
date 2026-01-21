package tictactoe.web.model;

import tictactoe.domain.model.GameState;

import java.util.UUID;

public class GameSessionDto {
    private UUID sessionId;
    private BoardDto board;

    private UUID player1Id;
    private UUID player2Id;
    private UUID playerTurnId;
    private UUID winnerId;
    private GameState gameState;



    public GameSessionDto(UUID sessionId, BoardDto board, UUID player1Id, UUID player2Id, UUID playerTurnId, UUID winnerId, GameState gameState) {
        this.sessionId = sessionId;
        this.board = board;
        this.player1Id = player1Id;
        this.player2Id = player2Id;
        this.playerTurnId = playerTurnId;
        this.winnerId = winnerId;
        this.gameState = gameState;
    }

    public UUID getSessionId() {
        return sessionId;
    }

    public BoardDto getBoard() {
        return board;
    }

    public UUID getPlayer1Id() {
        return player1Id;
    }
    public UUID getPlayer2Id() {
        return player2Id;
    }
    public UUID getPlayerTurnId() {
        return playerTurnId;
    }
    public UUID getWinnerId() {
        return winnerId;
    }
    public GameState getGameState() {
        return gameState;
    }
}
