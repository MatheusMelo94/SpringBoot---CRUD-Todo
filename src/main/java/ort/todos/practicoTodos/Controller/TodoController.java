package ort.todos.practicoTodos.Controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import ort.todos.practicoTodos.Dtos.CreateTodoRequest;
import ort.todos.practicoTodos.Dtos.TodoResponse;
import ort.todos.practicoTodos.Mapper.TodoMapper;
import ort.todos.practicoTodos.Model.Todo;
import ort.todos.practicoTodos.Repository.TodoRepo;

import java.util.List;

@RestController
@RequestMapping("/Todo")
public class TodoController {

    private final TodoRepo todoRepo;


     public TodoController(TodoRepo todoRepo) {
        this.todoRepo = todoRepo;
    }

    @PostMapping("/addTodo")
    public TodoResponse addTodo(@Valid  @RequestBody CreateTodoRequest request) {
         Todo saved = todoRepo.save(TodoMapper.fromCreateRequest(request)); // Converting from body to Object.
        return TodoMapper.toResponse(saved); // I just shared the DTO To response, getting rid of attibuts that I don't want enduser to be able to see it.

    }

    @GetMapping("/getTodoById")
    public TodoResponse getTodoById(@RequestParam String id){
         Todo saved  = todoRepo.findById(id).orElse(null);
         return TodoMapper.toResponse(saved);
//
    }

    @PatchMapping("/updateTodo")
    public TodoResponse updateTodo(@RequestBody CreateTodoRequest request,  @RequestParam String id){
        Todo todo1 = todoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id " + id));

        todo1.setCompleted(TodoMapper.fromCreateRequest(request).getCompleted());
         todo1.setText(TodoMapper.fromCreateRequest(request).getText());

        return TodoMapper.toResponse(todo1);
    }

    @DeleteMapping("/deleteTodoById")
    public TodoResponse deleteTodoById(@RequestParam String id){
        Todo todo1 = todoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id " + id));
        todoRepo.deleteById(todo1.getId());
        return TodoMapper.toResponse(todo1);
    }

    @GetMapping("/getAllTodo")
    public List<TodoResponse> getAllTodo() {
        return todoRepo.findAll().stream()
                .map(TodoMapper::toResponse)
                .toList();
    }

}
