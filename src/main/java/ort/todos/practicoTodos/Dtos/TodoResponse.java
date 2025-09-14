package ort.todos.practicoTodos.Dtos;

import java.time.Instant;

public record TodoResponse (
    String id,
    String text,
    Boolean completed,
    Instant createdAt,
    Instant updatedAt){}
