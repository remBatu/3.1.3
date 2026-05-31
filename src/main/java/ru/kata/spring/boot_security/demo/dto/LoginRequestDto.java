package ru.kata.spring.boot_security.demo.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDto(
        @NotBlank(message = "Логин не должен быть пустым")
        String username,

        @NotBlank(message = "Пароль не должен быть пустым")
        String password
) {
}