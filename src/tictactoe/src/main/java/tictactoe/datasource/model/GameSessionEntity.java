package tictactoe.datasource.model;


import jakarta.persistence.*;
import tictactoe.domain.model.GameState;

import java.util.UUID;

@Entity
@Table(name = "game_sessions")
public class GameSessionEntity {
    @Id
    private  UUID gameSessionId;

    @Embedded
    private BoardEntity board;

    @Column(nullable = false)
    private UUID player1Id;

    @Column
    private UUID player2Id;

    @Column
    private UUID playerTurnId;

    @Column
    private UUID winnerId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GameState gameState;

    public GameSessionEntity() {
        this.board = new BoardEntity();
    }

    public GameSessionEntity(
            UUID gameSessionId,
            BoardEntity board,
            UUID player1Id,
            UUID player2Id,
            UUID playerTurnId,
            UUID winnerId,
            GameState gameState
    ) {
        this.gameSessionId = gameSessionId;
        this.board = board;
        this.player1Id = player1Id;
        this.player2Id = player2Id;
        this.playerTurnId = playerTurnId;
        this.winnerId = winnerId;
        this.gameState = gameState;
    }

    public UUID getGameSessionId() {
        return gameSessionId;
    }

    public BoardEntity getBoard() {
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
