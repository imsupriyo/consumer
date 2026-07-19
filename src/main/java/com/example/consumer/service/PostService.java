package com.example.consumer.service;

import com.example.consumer.DTO.Post;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.*;

import java.util.List;

@HttpExchange //(url = "https://jsonplaceholder.typicode.com/posts")
public interface PostService {
    @GetExchange
    List<Post> findAll();

    @GetExchange("/{id}")
    Post findById(@PathVariable Long id);

    @PostExchange
    Post create(@RequestBody Post post);

    @PutExchange("/{id}")
    Post update(@PathVariable Long id, @RequestBody Post post);

    @DeleteExchange("/{id}")
    void delete(@PathVariable Long id);
}
