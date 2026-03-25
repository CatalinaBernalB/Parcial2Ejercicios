package com.icesi.bu_app.service;

import java.util.Optional;

import org.springframework.data.domain.Page;

import com.icesi.bu_app.model.User;

public interface IUserService {
    Page<User> getAllUsers();

    Optional<User> findById(Integer id);

    User save(User user);

    User update(Integer id, User user);

    void remove(Integer id);
}
