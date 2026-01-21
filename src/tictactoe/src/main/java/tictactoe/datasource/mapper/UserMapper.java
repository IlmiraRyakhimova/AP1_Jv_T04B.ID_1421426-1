package tictactoe.datasource.mapper;

import tictactoe.datasource.model.UserEntity;
import tictactoe.domain.model.User;

public class UserMapper {

    public User toDomain(UserEntity userEntity) {
        return new User(
            userEntity.getId(),
            userEntity.getLogin(),
            userEntity.getPassword()
        );
    }

    public UserEntity toEntity(User user) {
        return new UserEntity(
            user.getId(),
            user.getLogin(),
            user.getPassword()
        );
    }
}
