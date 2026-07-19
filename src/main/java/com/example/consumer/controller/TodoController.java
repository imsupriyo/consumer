package com.example.consumer.controller;

import com.example.consumer.DTO.Todo;
import com.example.consumer.service.RestClientTodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RestController
@RequiredArgsConstructor
@RequestMapping("/todos")
public class TodoController {

    private final RestClientTodoService restClientTodoService;

    @GetMapping
    public ResponseEntity<List<Todo>> todos() {
        return ResponseEntity.ok(restClientTodoService.findAllTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Todo> findTodoById(@PathVariable Long id) {
        return ResponseEntity.ok(restClientTodoService.findTodoById(id));
    }

    @PostMapping
    public ResponseEntity<Todo> createTodo(@RequestBody Todo todo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(restClientTodoService.create(todo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Todo> update(@PathVariable Long id, @RequestBody Todo todo) {
        return ResponseEntity.ok(restClientTodoService.update(id, todo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTodo(@PathVariable Long id) {
        restClientTodoService.delete(id);
        return ResponseEntity.ok("Todo has been deleted");
    }


}
