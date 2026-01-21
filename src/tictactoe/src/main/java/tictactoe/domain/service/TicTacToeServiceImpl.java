package tictactoe.domain.service;

import tictactoe.datasource.mapper.GameSessionMapper;
import tictactoe.datasource.repository.GameRepository;
import tictactoe.domain.model.Board;
import tictactoe.domain.model.GameSession;
import tictactoe.domain.model.GameState;
import tictactoe.domain.model.Symbol;


import java.util.List;
import java.util.UUID;

public class TicTacToeServiceImpl implements TicTacToeService {

    private final GameRepository gameRepository;
    private final GameSessionMapper gameSessionMapper;

    public TicTacToeServiceImpl(GameRepository gameRepository, GameSessionMapper gameSessionMapper) {
        this.gameRepository = gameRepository;
        this.gameSessionMapper = gameSessionMapper;
    }

    @Override
    public GameSession createGameWithComputer(UUID player1Id) {
        GameSession newSession = new GameSession(player1Id);
        gameRepository.save(gameSessionMapper.toEntity(newSession));
        return newSession;
    }

    public GameSession createGameForPlayers(UUID player1Id) {
        GameSession newSession = new GameSession(player1Id, true);
        gameRepository.save(gameSessionMapper.toEntity(newSession));
        return newSession;
    }

    public boolean joinGame(UUID sessionId, UUID player2Id) {
        GameSession session = getGame(sessionId);
        if (session.getGameState() != GameState.WAITING_FOR_PLAYERS) {
            throw new IllegalStateException("Game is not available to join");
        }

        if (session.getPlayer1Id().equals(player2Id)) {
            throw new IllegalStateException("Cannot join your own game");
        }
        GameSession updatedSession = new GameSession(
                session.getSessionId(),
                session.getBoard(),
                session.getPlayer1Id(),
                player2Id,
                session.getPlayer1Id(),
                session.getWinnerId(),
                GameState.IN_PROGRESS
        );
        gameRepository.save(gameSessionMapper.toEntity(updatedSession));
        return true;
    }

    private GameSession makeMoveComputer(UUID sessionId, Board newBoard) {
        GameSession session = getGame(sessionId);

        UUID humanPlayerId = session.getPlayer1Id();

        if (!isGameValid(sessionId, newBoard, humanPlayerId)) {
            throw new IllegalStateException("Invalid game state");
        }

        int[][] newBoardArray = newBoard.getBoard();

        Symbol winnerSymbol = checkWinner(newBoardArray);

        if (winnerSymbol != null || noMovesLeft(newBoardArray)) {
           GameState gameState = winnerSymbol != null ? GameState.WON : GameState.DRAW;
           UUID winnerId = winnerSymbol != null ? humanPlayerId : null;
            GameSession updatedSession = new GameSession(
                   sessionId,
                   new Board(newBoardArray),
                   humanPlayerId,
                   session.getPlayer2Id(),
                   null,
                   winnerId,
                   gameState
            );
            gameRepository.save(gameSessionMapper.toEntity(updatedSession));
            return updatedSession;
        }

        Symbol computerSymbol = Symbol.o;
        int bestScore = Integer.MIN_VALUE;
        int bestRow = -1;
        int bestCol = -1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (newBoardArray[i][j] == 0) {
                    newBoardArray[i][j] = symbolToInt(computerSymbol);
                    int score = minimax(newBoardArray, false);
                    newBoardArray[i][j] = 0;
                    if (score > bestScore) {
                        bestScore = score;
                        bestRow = i;
                        bestCol = j;
                    }
                }
            }
        }

        if (bestRow != -1 && bestCol != -1) {
            newBoardArray[bestRow][bestCol] = symbolToInt(computerSymbol);
        } else {
            throw new IllegalStateException("No valid moves found");
        }

        winnerSymbol = checkWinner(newBoardArray);

        GameState gameState = determineGameState(winnerSymbol, newBoardArray);
        UUID winnerId = winnerSymbol == computerSymbol ? session.getPlayer2Id() : null;
        UUID nextTurnId = gameState == GameState.IN_PROGRESS ? humanPlayerId : null;

        GameSession updatedSession = new GameSession(
                sessionId,
                new Board(newBoardArray),
                humanPlayerId,
                session.getPlayer2Id(),
                nextTurnId,
                winnerId,
                gameState
        );

        gameRepository.save(gameSessionMapper.toEntity(updatedSession));
        return updatedSession;
    }

    private GameSession makeMovePlayer(UUID sessionId, Board newBoard, UUID playerId) {
        GameSession session = getGame(sessionId);

        if (!isGameValid(sessionId, newBoard, playerId)) {
            throw new IllegalStateException("Invalid game state");
        }

        int[][] newBoardArray = newBoard.getBoard();

        Symbol winnerSymbol = checkWinner(newBoardArray);

        GameState gameState = determineGameState(winnerSymbol, newBoardArray);
        UUID winnerId = null;
        UUID nextTurnId = null;

        if (winnerSymbol != null) {
            winnerId = playerId;
        } else if (gameState == GameState.IN_PROGRESS) {
            nextTurnId = playerId.equals(session.getPlayer1Id()) ? session.getPlayer2Id() : session.getPlayer1Id();
        }

        GameSession updatedSession = new GameSession(
                sessionId, newBoard, session.getPlayer1Id(), session.getPlayer2Id(),
                nextTurnId, winnerId, gameState
        );
        gameRepository.save(gameSessionMapper.toEntity(updatedSession));
        return updatedSession;
    }

    @Override
    public GameSession makeMove(UUID sessionId, Board newBoard, UUID playerId) {
        GameSession session = getGame(sessionId);
        if (session.isComputerGame()) {
            return makeMoveComputer(sessionId, newBoard);
        } else {
            return makeMovePlayer(sessionId, newBoard, playerId);
        }
    }



    @Override
    public boolean isGameValid(UUID sessionId, Board newBoard, UUID playerId) {

        GameSession session = getGame(sessionId);

        int[][] prevBoardArray = session.getBoard().getBoard();

        if (checkWinner(prevBoardArray) != null || noMovesLeft(prevBoardArray)) {
            throw new IllegalStateException("Game is already finished");
        }

        if (!playerId.equals(session.getPlayerTurnId())) {
            throw new IllegalStateException("Not your turn");
        }

        Symbol playerSymbol = session.getPlayerSymbol(playerId);
        int playerValue = symbolToInt(playerSymbol);

        int[][] newBoardArray = newBoard.getBoard();
        int diffCount = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (prevBoardArray[i][j] != newBoardArray[i][j]) {
                    if (prevBoardArray[i][j] == 0 && newBoardArray[i][j] == playerValue) {
                        diffCount++;
                    } else {
                        return false;
                    }
                }
            }
        }
        return diffCount == 1;
    }

    private GameState determineGameState(Symbol winnerSymbol, int[][] board) {
        if (winnerSymbol != null) {
            return GameState.WON;
        }
        if (noMovesLeft(board)) {
            return GameState.DRAW;
        }
        return GameState.IN_PROGRESS;
    }

    @Override
    public boolean isGameOver(UUID sessionId) {
        GameSession session = getGame(sessionId);
        GameState state = session.getGameState();
        return state == GameState.WON || state == GameState.DRAW;
    }

    private Symbol checkWinner(int[][] board) {
        for (int i = 0; i < 3; i++) {
            if (intToSymbol(board[i][0]) != null && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return intToSymbol(board[i][0]);
            }

            if (intToSymbol(board[0][i]) != null && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                return intToSymbol(board[0][i]);
            }
        }

        if (intToSymbol(board[0][0]) != null && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return intToSymbol(board[0][0]);
        }

        if (intToSymbol(board[0][2]) != null && board [0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return intToSymbol(board[0][2]);
        }

        return null;

    }

    private boolean noMovesLeft(int[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    private int minimax(int[][] board, boolean isMax) {
        Symbol winner = checkWinner(board);
        if (winner == Symbol.o) return 10;
        if (winner == Symbol.x) return -10;
        if (noMovesLeft(board)) return 0;

        if (isMax) {
            int bestScore = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == 0) {
                        board[i][j] = symbolToInt(Symbol.o);
                        int score = minimax(board, false);
                        board[i][j] = 0;
                        bestScore = Math.max(bestScore, score);
                    }
                }
            }
            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == 0) {
                        board[i][j] = symbolToInt(Symbol.x);
                        int score = minimax(board, true);
                        board[i][j] = 0;
                        bestScore = Math.min(bestScore, score);
                    }
                }
            }
            return bestScore;
        }
    }

    private Symbol intToSymbol(int value) {
        return switch (value) {
            case 1 -> Symbol.x; // Human
            case 2 -> Symbol.o; // Computer
            default -> null;
        };
    }

    private int symbolToInt(Symbol symbol) {
        return switch (symbol) {
            case x -> 1;
            case o -> 2;
        };
    }

    public GameSession getGame(UUID sessionId) {
        return gameSessionMapper.toDomain(gameRepository.findById(sessionId).orElseThrow(
                () -> new IllegalStateException("No game found")));
    }

    public List<GameSession> getAvailableGames() {
        return gameRepository.findByGameState(GameState.WAITING_FOR_PLAYERS)
                .stream()
                .map(gameSessionMapper::toDomain)
                .toList();
    }

}
