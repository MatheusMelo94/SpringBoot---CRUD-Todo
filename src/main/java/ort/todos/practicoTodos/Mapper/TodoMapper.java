package ort.todos.practicoTodos.Mapper;

import ort.todos.practicoTodos.Dtos.CreateTodoRequest;
import ort.todos.practicoTodos.Dtos.TodoResponse;
import ort.todos.practicoTodos.Model.Todo;

public class TodoMapper {

    // Entity - DTO
    public static TodoResponse toResponse(Todo todo){
        return new TodoResponse(
                todo.getId(),
                todo.getText(),
                todo.getCompleted(),
                todo.getCreatedAt(),
                todo.getUpdatedAt()
        );
    }


    // DTO - Entiy
    //DTO stands for Data Transfer Obejcts
    public static Todo fromCreateRequest(CreateTodoRequest request){
        Todo todo = new Todo();
        todo.setText(request.text());
        todo.setCompleted(request.completed() != null ? request.completed(): false);
        return todo;
    }
}
