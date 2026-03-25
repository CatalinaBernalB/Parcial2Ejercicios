package com.icesi.bu_app.service.impl;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.icesi.bu_app.model.Role;
import com.icesi.bu_app.model.User;
import com.icesi.bu_app.repository.IUserRepository;
import com.icesi.bu_app.service.IRoleService;
import com.icesi.bu_app.service.IUserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService{
    
    private final IUserRepository userRepository;

    private final IRoleService roleService;
    
    @Override
    public Page<User> getAllUsers() {
        PageRequest pageable = PageRequest.of(0, 10);
        return userRepository.findAll(pageable);
    }

    @Override
    public Optional<User> findById(Integer id) {
        return userRepository.findById(id);
    }

    @Override
    public User save(User user) {
       if (user.getRole() == null || user.getRole().getId() == null) {
            throw new RuntimeException("User must have a role");
        }

        Role role = roleService.findById(user.getRole().getId());
        user.setRole(role);

        return userRepository.save(user);
    }

    @Override
    public User update(Integer id, User user) {
       
        User foundUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        // Business logic validation
        if (user.getRole() == null || user.getRole().getId() == null) {
            throw new RuntimeException("User must have a role");
        }

        Role role = roleService.findById(user.getRole().getId());

        foundUser.setName(user.getName());
        foundUser.setEmail(user.getEmail());
        foundUser.setPassword(user.getPassword());
        foundUser.setBirthDate(user.getBirthDate());
        foundUser.setSex(user.getSex());
        foundUser.setRole(role);

        return userRepository.save(foundUser);
    }

    @Override
    public void remove(Integer id) {
        userRepository.deleteById(id);
    }

}
