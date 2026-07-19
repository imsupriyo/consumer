package com.example.consumer.DTO;

public record Todo(Long userId, Long id, String title, boolean completed) {
}
