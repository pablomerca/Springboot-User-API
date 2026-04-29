package com.gl.sistemaUsuarios.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.gl.sistemaUsuarios.model.User;
import com.gl.sistemaUsuarios.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User register(User user) {
        String passwordHash = encoder.encode(user.getPasswordHash());
        user.setPasswordHash(passwordHash);
        User created = repository.save(user);
        return created;
    }

    public String login(String email, String password) {
        User user = repository.findByEmail(email)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (!encoder.matches(password, user.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid password");
        }

        return "Login successful";
    }



}
