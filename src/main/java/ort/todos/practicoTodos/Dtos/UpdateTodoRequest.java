package ort.todos.practicoTodos.Dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateTodoRequest(
        @NotBlank(message ="text is required")
        @Size(max=200, message="text must be <=200 chars")
        String text,
        Boolean completed
){}