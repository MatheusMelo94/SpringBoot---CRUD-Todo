package ort.todos.practicoTodos.Dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTodoRequest (
    @NotBlank(message ="text is required")
    @Size(max=200, message="text must be <=200chars")
    String text,
    Boolean completed){}

