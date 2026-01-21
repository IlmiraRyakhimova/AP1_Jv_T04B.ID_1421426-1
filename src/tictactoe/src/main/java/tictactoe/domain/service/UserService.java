package tictactoe.domain.service;

import tictactoe.domain.model.User;

import java.util.UUID;

public interface UserService {
    User createUser(String login, String password);
    User getUserByLogin(String login);
    boolean existsByLogin(String login);
    User getUserById(UUID id);
    UUID getCurrentUserId();
}
