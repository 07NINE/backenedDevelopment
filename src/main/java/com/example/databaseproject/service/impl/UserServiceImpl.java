package com.example.databaseproject.service.impl;

import com.example.databaseproject.entity.User;
import com.example.databaseproject.mapper.UserMapper;
import com.example.databaseproject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    public Optional<User> getUserById(Long userId) {
        return userMapper.findByUserId(userId);
    }
} 