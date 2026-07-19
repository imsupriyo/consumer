package com.example.consumer.service;

import com.example.consumer.DTO.Todo;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.*;

import java.util.List;

@HttpExchange //(url = "https://jsonplaceholder.typicode.com/todos")
public interface TodoService {

    @GetExchange
    List<Todo> findAll();

    @GetExchange("/{id}")
    Todo findById(@PathVariable Long id);

    @PostExchange
    Todo create(@RequestBody Todo todo);

    @PutExchange("/{id}")
    Todo update(@PathVariable Long id, @RequestBody Todo todo);

    @DeleteExchange("/{id}")
    void delete(@PathVariable Long id);
}
