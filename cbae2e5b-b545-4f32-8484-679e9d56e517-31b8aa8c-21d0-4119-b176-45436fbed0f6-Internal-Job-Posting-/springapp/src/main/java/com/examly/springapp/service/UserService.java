package com.examly.springapp.service;

import com.examly.springapp.model.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User saveUser(User user);
    List<User> getAllUsers();
    Optional<User> getUserById(Long userId);
    User updateUser(Long userId, User user);
    void deleteUser(Long userId);
}
