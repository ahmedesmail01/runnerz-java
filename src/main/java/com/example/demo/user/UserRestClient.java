package com.example.demo.user;

import java.util.List;
import java.util.Optional;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class UserRestClient {
    private final RestClient restClient;

    public UserRestClient(RestClient.Builder builder) {

        this.restClient = builder.baseUrl("https://jsonplaceholder.typicode.com/").build();

    };

    public List<User> findAll() {
        return restClient.get().uri("/users").retrieve().body(new ParameterizedTypeReference<>() {
        });
    }

    public Optional<User> findById(Integer id) {
        return Optional.ofNullable(restClient.get().uri("/users/{id}", id).retrieve().body(User.class));
    }

}
