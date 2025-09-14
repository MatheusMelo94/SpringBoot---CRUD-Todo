package ort.todos.practicoTodos.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
@Document("todos") // Marks the class as a MongoDB document. The string "todos" sets the collection name in Mongo.
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Todo {
    @Id // Marks the field as the primary key. In MongoDB this is mapped to the _id field.
    // Usually you use String (which will hold Mongo’s ObjectId)
    private String id;
    private String text;
    private Boolean completed;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;
}
