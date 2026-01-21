package tictactoe.web.mapper;

import tictactoe.domain.model.User;
import tictactoe.web.model.UserDto;

public class UserDtoMapper {

    public UserDto toDto(User user) {
        return new UserDto(
            user.getId(),
            user.getLogin()
        );
    }
}
