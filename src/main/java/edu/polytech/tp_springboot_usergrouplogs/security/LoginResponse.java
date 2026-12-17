package edu.polytech.tp_springboot_usergrouplogs.security;

import edu.polytech.tp_springboot_usergrouplogs.entities.User;

// Réponse du login : le token JWT + l'utilisateur connecté (sans son mot de passe).
public class LoginResponse {

    private final String token;
    private final User user;

    public LoginResponse(String token, User user) {
        this.token = token;
        this.user = user;
    }

    public String getToken() { return token; }
    public User getUser() { return user; }
}
