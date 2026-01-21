package tictactoe.domain.service;

import tictactoe.web.model.SignUpRequest;

import java.util.UUID;

public interface AuthService {
    boolean signUp(SignUpRequest signUpRequest);
    UUID authenticate(String authHeader);
}
