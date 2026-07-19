package com.example.consumer.service;

import com.example.consumer.DTO.Todo;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class RestClientTodoService {
    private final RestClient restClient;

    private static final String TODOS_API = "/todos";

    public RestClientTodoService(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://jsonplaceholder.typicode.com")
                .defaultHeader("Accept", "application/json")
                .build();
    }

    public List<Todo> findAllTodos() {
        return restClient.get()
                .uri(TODOS_API)
                .retrieve()
                .onStatus(HttpStatusCode::isError,
                        ((request, response) -> new IllegalStateException("Failed to retrieve todos")))
                .body(new ParameterizedTypeReference<List<Todo>>() {
                });
    }

    public Todo findTodoById(Long id) {
        return restClient.get()
                .uri(TODOS_API + "/{id}", id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        ((request, response) -> new IllegalArgumentException("No todo found with id: " + id)))
                .body(Todo.class);
    }

    public Todo create(Todo todo) {
        return restClient.post()
                .uri(TODOS_API)
                .body(todo)
                .retrieve()
                .body(Todo.class);
    }

    public Todo update(Long id, Todo todo) {
        return restClient.put()
                .uri(TODOS_API + "/{id}", id)
                .body(todo)
                .retrieve()
                .body(Todo.class);
    }

    public void delete(Long id) {
        restClient.delete()
                .uri(TODOS_API + "/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
