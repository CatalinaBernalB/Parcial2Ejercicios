package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.demo.model.User;

public interface IUserService {

    Page<User> getAllUsers();

    User save(User user);

    void remove(Integer id);
}
