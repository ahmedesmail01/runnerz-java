package com.example.demo.user;

import java.util.List;

public interface UserHttpClient {
    List<User> findAll();

    User findById(Integer id);
}
