package com.ms.user.service.service.impl;

import com.ms.user.service.entities.User;
import com.ms.user.service.exceptions.ResourseNotFound;
import com.ms.user.service.repositories.UserRepository;
import com.ms.user.service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Override
    public User save(User user) {
        String randomUserId=UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String UserId) {
        return userRepository.findById(UserId).orElseThrow(()-> new ResourseNotFound("User with id is not found on server : "+UserId));
    }
}
