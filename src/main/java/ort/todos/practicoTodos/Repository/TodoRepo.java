package ort.todos.practicoTodos.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ort.todos.practicoTodos.Model.Todo;

@Repository
public interface TodoRepo  extends MongoRepository <Todo, String> {

}
