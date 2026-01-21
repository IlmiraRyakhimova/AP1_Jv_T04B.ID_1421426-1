package tictactoe.domain.service;

import org.springframework.security.core.context.SecurityContextHolder;
import tictactoe.web.model.SignUpRequest;

import java.util.Base64;
import java.util.UUID;

public class AuthServiceImpl implements AuthService {

    private final UserService userService;

    public AuthServiceImpl(UserService userService) {
        this.userService = userService;
    }


    @Override
    public boolean signUp(SignUpRequest signUpRequest) {
        try {
            userService.createUser(signUpRequest.getLogin(), signUpRequest.getPassword());
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public UUID authenticate(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Basic ")) {
            return null;
        }
        String base64Credentials = authHeader.substring("Basic ".length());
        String credentials = new String(Base64.getDecoder().decode(base64Credentials));
        String[] values = credentials.split(":", 2);
        if (values.length != 2) {
            return null;
        }
        String login = values[0];
        String password = values[1];
        var user = userService.getUserByLogin(login);
        if (user != null && user.getPassword().equals(password)) {
            return user.getId();
        }
        return null;
    }

}
