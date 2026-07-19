package com.example.consumer.config;

import com.example.consumer.service.PostService;
import com.example.consumer.service.TodoService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.support.RestClientHttpServiceGroupConfigurer;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(group = "todos", types = TodoService.class)
@ImportHttpServices(group = "posts", types = PostService.class)
public class HttpServiceClientConfig {

    @Bean
    RestClientHttpServiceGroupConfigurer groupConfigurer() {
        return groups -> {
            groups.filterByName("todos").forEachClient(
                    (group, restClientBuilder) -> {
                        restClientBuilder.baseUrl("https://jsonplaceholder.typicode.com/todos")
                                .requestInterceptor((request, body, execution) -> {
                                    return execution.execute(request, body);
                                }).build();
                    }
            );

            groups.filterByName("posts").forEachClient(
                    (group, restClientBuilder) -> {
                        restClientBuilder.baseUrl("https://jsonplaceholder.typicode.com/posts")
                                .requestInterceptor((request, body, execution) -> {
                                    return execution.execute(request, body);
                                }).build();
                    }
            );
        };
    }
}