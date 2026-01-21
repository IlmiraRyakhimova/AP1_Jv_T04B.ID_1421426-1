package tictactoe.domain.model;

import java.util.UUID;

public class User {
    private final UUID id;
    private String login;
    private String password;

    public User(String login, String password) {
        this.id = UUID.randomUUID();
        this.login = login;
        this.password = password;
    }
    public User(UUID id, String login) {
        this.id = id;
        this.login = login;
        this.password = null;
    }

    public User(UUID id, String login, String password) {
        this.id = id;
        this.login = login;
        this.password = password;
    }

    public UUID getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

}

