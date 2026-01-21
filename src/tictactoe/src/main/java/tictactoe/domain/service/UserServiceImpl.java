package tictactoe.domain.service;

import org.springframework.security.core.context.SecurityContextHolder;
import tictactoe.datasource.mapper.UserMapper;
import tictactoe.datasource.repository.UserRepository;
import tictactoe.domain.model.User;

import java.util.UUID;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public User createUser(String login, String password) {
        if (userRepository.findByLogin(login) != null) {
            throw new IllegalArgumentException("User with login " + login + " already exists.");
        }
        User user = new User(login, password);
        userRepository.save(userMapper.toEntity(user));
        return user;


    }

    @Override
    public User getUserByLogin(String login) {
        User user = userMapper.toDomain(userRepository.findByLogin(login));
        if (user == null) {
            throw new IllegalArgumentException("User with login " + login + " does not exist.");
        }
        return user;
    }

    @Override
    public boolean existsByLogin(String login) {
        return userRepository.findByLogin(login) != null;
    }

    @Override
    public User getUserById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::toDomain)
                .orElseThrow(() -> new IllegalArgumentException("User with id " + id + " does not exist."));
    }

    @Override
    public UUID getCurrentUserId() {
        return (UUID) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
