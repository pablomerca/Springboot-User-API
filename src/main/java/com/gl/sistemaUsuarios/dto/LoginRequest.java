package com.gl.sistemaUsuarios.dto;

// DTO
public record LoginRequest(
    @jakarta.validation.constraints.Email String email,
    @jakarta.validation.constraints.NotBlank String password
) {}
