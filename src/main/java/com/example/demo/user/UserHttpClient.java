package com.example.demo.user;

import java.util.List;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange("/users")
public interface UserHttpClient {
    @GetExchange
    List<User> findAll();

    @GetExchange("/{id}")
    User findById(Integer id);
}
