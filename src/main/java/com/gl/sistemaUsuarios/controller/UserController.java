package com.gl.sistemaUsuarios.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gl.sistemaUsuarios.dto.UserDto;
import com.gl.sistemaUsuarios.dto.LoginRequest;
import com.gl.sistemaUsuarios.model.User;
import com.gl.sistemaUsuarios.service.UserService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody UserDto user) {

        User created = service.register(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest req) {

        String message = service.login(req.email(), req.password());
        return ResponseEntity.ok(message);
    }

    @GetMapping
    public List<User> getUsers() {
        return service.getUsers();
    }
    
    

}
