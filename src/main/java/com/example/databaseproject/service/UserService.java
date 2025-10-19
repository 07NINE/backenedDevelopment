package com.example.databaseproject.service;

import com.example.databaseproject.entity.User;
import java.util.Optional;

public interface UserService {
    Optional<User> getUserById(Long userId);
} 