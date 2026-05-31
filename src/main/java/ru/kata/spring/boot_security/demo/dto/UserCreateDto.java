package ru.kata.spring.boot_security.demo.dto;

import java.util.List;

public record UserCreateDto(
        String firstName,
        String lastName,
        Integer age,
        String email,
        String password,
        List<String> roles) {
}
