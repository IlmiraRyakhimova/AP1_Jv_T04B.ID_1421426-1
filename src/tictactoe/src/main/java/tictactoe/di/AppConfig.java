package tictactoe.di;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tictactoe.datasource.mapper.BoardMapper;
import tictactoe.datasource.mapper.GameSessionMapper;
import tictactoe.datasource.mapper.UserMapper;
import tictactoe.datasource.repository.GameRepository;
import tictactoe.datasource.repository.UserRepository;
import tictactoe.domain.service.*;
import tictactoe.web.mapper.BoardDtoMapper;
import tictactoe.web.mapper.GameSessionDtoMapper;
import tictactoe.web.mapper.UserDtoMapper;


@Configuration
public class AppConfig {

    @Bean
    public BoardMapper boardMapper() {
        return new BoardMapper();
    }

    @Bean
    public BoardDtoMapper boardDtoMapper() {
        return new BoardDtoMapper();
    }

    @Bean
    public GameSessionMapper gameSessionMapper(BoardMapper boardMapper) {
        return new GameSessionMapper(boardMapper);
    }


    @Bean
    public GameSessionDtoMapper gameSessionDtoMapper(BoardDtoMapper boardDtoMapper) {
        return new GameSessionDtoMapper(boardDtoMapper);
    }

    @Bean
    UserMapper userMapper() {
        return new UserMapper();
    }

    @Bean
    UserDtoMapper userDtoMapper() {
        return new UserDtoMapper();
    }

    @Bean
    public TicTacToeService service(GameRepository repository, GameSessionMapper gameSessionMapper) {
        return new TicTacToeServiceImpl(repository, gameSessionMapper);
    }

    @Bean
    public UserService userService (UserRepository repository, UserMapper userMapper) {
        return new UserServiceImpl(repository, userMapper);
    }

    @Bean
    public AuthService authService(UserService userService) {
        return new AuthServiceImpl(userService);
    }
}
