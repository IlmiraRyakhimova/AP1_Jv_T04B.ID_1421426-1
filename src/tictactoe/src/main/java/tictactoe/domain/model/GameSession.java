package tictactoe.domain.model;

import java.util.UUID;

public class GameSession {
    private static final UUID COMPUTER_ID = new UUID(0L, 1L);
    private final UUID sessionId;
    private final Board board;
    private final UUID player1Id;
    private final UUID player2Id;
    private final UUID playerTurnId;
    private final UUID winnerId;
    private final GameState gameState;

    public GameSession(UUID player1Id) {
        this.sessionId = UUID.randomUUID();
        this.board = new Board();
        this.player1Id = player1Id;
        this.player2Id = COMPUTER_ID;
        this.playerTurnId = player1Id;
        this.winnerId = null;
        this.gameState = GameState.IN_PROGRESS;
    }



    public GameSession(UUID player1Id, boolean isWaitingForPlayer) {
        this.sessionId = UUID.randomUUID();
        this.board = new Board();
        this.player1Id = player1Id;
        this.player2Id = null;
        this.playerTurnId = null;
        this.winnerId = null;
        this.gameState = GameState.WAITING_FOR_PLAYERS;
    }

    public GameSession(
            UUID sessionId,
            Board board,
            UUID player1Id,
            UUID player2Id,
            UUID playerTurnId,
            UUID winnerId,
            GameState gameState
    ) {
        this.sessionId = sessionId;
        this.board = board;
        this.player1Id = player1Id;
        this.player2Id = player2Id;
        this.playerTurnId = playerTurnId;
        this.winnerId = winnerId;
        this.gameState = gameState;
    }

    public boolean isComputerGame() {
        return COMPUTER_ID.equals(player2Id);
    }




    public UUID getSessionId() {
        return sessionId;
    }

    public Board getBoard() {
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

    public Symbol getPlayerSymbol(UUID playerId) {
        if (playerId.equals(player1Id)) {
            return Symbol.x;
        }
        if (playerId.equals(player2Id)) {
            return Symbol.o;
        }
        throw new IllegalArgumentException("Player not in game");
    }



}
