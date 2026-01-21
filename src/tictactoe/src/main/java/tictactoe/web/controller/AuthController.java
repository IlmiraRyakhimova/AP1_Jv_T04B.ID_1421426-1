package tictactoe.web.controller;

import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tictactoe.datasource.model.UserEntity;
import tictactoe.datasource.repository.UserRepository;
import tictactoe.domain.model.User;
import tictactoe.domain.service.AuthService;
import tictactoe.domain.service.UserService;
import tictactoe.web.mapper.UserDtoMapper;
import tictactoe.web.model.SignUpRequest;
import tictactoe.web.model.UserDto;

import java.util.UUID;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    private final UserService userService;
    private final UserDtoMapper userDtoMapper;

    public AuthController(AuthService authService, UserService userService, UserDtoMapper userDtoMapper) {
        this.authService = authService;
        this.userService = userService;
        this.userDtoMapper = userDtoMapper;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signUp(@RequestBody SignUpRequest request) {
        boolean success = authService.signUp(request);
        if (success) {
            User user = userService.getUserByLogin(request.getLogin());
            if (user == null) {
                return ResponseEntity.status(500).build();
            }
            UserDto userDto = userDtoMapper.toDto(user);
            return ResponseEntity.ok(userDto);
        } else {
            return ResponseEntity.status(409).build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<UUID> login(@RequestHeader("Authorization") String authHeader) {
        UUID userId = authService.authenticate(authHeader);
        if (userId != null) {
            return ResponseEntity.ok(userId);
        } else {
            return ResponseEntity.status(401).build();
        }
    }
}
