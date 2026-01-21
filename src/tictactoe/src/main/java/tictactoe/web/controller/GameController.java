package tictactoe.web.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tictactoe.datasource.mapper.GameSessionMapper;
import tictactoe.datasource.model.UserEntity;
import tictactoe.datasource.repository.GameRepository;
import tictactoe.domain.model.Board;
import tictactoe.domain.model.GameSession;
import tictactoe.domain.model.User;
import tictactoe.domain.service.AuthService;
import tictactoe.domain.service.TicTacToeService;
import tictactoe.domain.service.UserService;
import tictactoe.web.mapper.GameSessionDtoMapper;
import tictactoe.web.mapper.UserDtoMapper;
import tictactoe.web.model.GameSessionDto;
import tictactoe.web.model.UserDto;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/game")
public class GameController {

    private final TicTacToeService ticTacToeService;
    private final UserService userService;
    private final GameSessionDtoMapper gameSessionDtoMapper;
    private final UserDtoMapper userDtoMapper;


    public GameController(TicTacToeService ticTacToeService, UserService userService, GameSessionDtoMapper gameSessionDtoMapper, UserDtoMapper userDtoMapper) {
        this.ticTacToeService = ticTacToeService;
        this.userService = userService;
        this.gameSessionDtoMapper = gameSessionDtoMapper;
        this.userDtoMapper = userDtoMapper;
    }

    @PostMapping("/computer")
    public ResponseEntity<GameSessionDto> createGameWithComputer() {
        UUID playerId = userService.getCurrentUserId();
        GameSession newSession = ticTacToeService.createGameWithComputer(playerId);
        return ResponseEntity.ok(gameSessionDtoMapper.toDto(newSession));

    }

    @PostMapping("/multiplayer")
    public ResponseEntity<GameSessionDto> createGameForPlayers() {
        UUID playerId = userService.getCurrentUserId();
        GameSession newSession = ticTacToeService.createGameForPlayers(playerId);
        return ResponseEntity.ok(gameSessionDtoMapper.toDto(newSession));
    }

    @GetMapping("/available")
    public ResponseEntity<List<GameSessionDto>> getAvailableGames() {
        UUID playerId = userService.getCurrentUserId();
        List<GameSession> availableGames = ticTacToeService.getAvailableGames();
        if (availableGames.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        List<GameSessionDto> availableGamesDto = availableGames.stream()
                .map(gameSessionDtoMapper::toDto)
                .toList();
        return ResponseEntity.ok(availableGamesDto);
    }

    @PostMapping("/move/{sessionId}")
    public ResponseEntity<GameSessionDto> makeMove(@PathVariable UUID sessionId,
                                                   @RequestBody GameSessionDto gameSessionDto) {
        UUID playerId = userService.getCurrentUserId();
        GameSession gameSession = gameSessionDtoMapper.toDomain(gameSessionDto);

        if (!sessionId.equals(gameSession.getSessionId())) {
            return ResponseEntity.badRequest().build();
        }

        Board newBoard = gameSession.getBoard();
        GameSession updatedSession = ticTacToeService.makeMove(sessionId, newBoard, playerId);
        return ResponseEntity.ok(gameSessionDtoMapper.toDto(updatedSession));
    }

    @PostMapping("/join/{sessionId}")
    public ResponseEntity<GameSessionDto> joinGame(@PathVariable UUID sessionId) {
        UUID playerId = userService.getCurrentUserId();

        boolean joined = ticTacToeService.joinGame(sessionId, playerId);
        if (!joined) {
            return ResponseEntity.status(400).build();
        }
        GameSession gameSession = ticTacToeService.getGame(sessionId);
        return ResponseEntity.ok(gameSessionDtoMapper.toDto(gameSession));
    }

    @GetMapping("get/{sessionId}")
    public ResponseEntity<GameSessionDto> getGame(@PathVariable UUID sessionId) {
        UUID playerId = userService.getCurrentUserId();
        GameSession gameSession = ticTacToeService.getGame(sessionId);
        if (gameSession == null) {
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.ok(gameSessionDtoMapper.toDto(gameSession));
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable UUID id) {
        UUID requesterId = userService.getCurrentUserId();
        try {
            User user = userService.getUserById(id);
            UserDto userDto = userDtoMapper.toDto(user);
            return ResponseEntity.ok(userDto);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404).build();
        }
    }
}


