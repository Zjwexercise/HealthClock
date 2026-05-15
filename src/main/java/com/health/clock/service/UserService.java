package com.health.clock.service;

import com.health.clock.entity.User;

public interface UserService {
    User login(String username, String password);
    boolean register(User user);
    boolean deleteUser(Long id);
    boolean updateUser(User user);
}