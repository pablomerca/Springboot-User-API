package com.gl.sistemaUsuarios.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.gl.sistemaUsuarios.dto.UserDto;
import com.gl.sistemaUsuarios.model.User;
import com.gl.sistemaUsuarios.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User register(UserDto userDto) {
        if (repository.findByEmail(userDto.email()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        User user = new User();
        user.setName(userDto.name());
        user.setEmail(userDto.email());
        user.setPasswordHash(encoder.encode(userDto.password()));
        return repository.save(user);
    }

    public String login(String email, String password) {
        User user = repository.findByEmail(email)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (!encoder.matches(password, user.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid password");
        }

        return "Login successful";
    }

    public List<User> getUsers() {
        return repository.findAll();
    }



}
