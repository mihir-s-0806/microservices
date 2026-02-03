package com.ms.user.service.service;

import com.ms.user.service.entities.User;

import java.util.List;

public interface UserService {

    //Create user
    User save(User user);

    //get all users
    List<User> getAllUser();

    //get single user
    User getUser(String UserId);

    //TODO: Delete user
    //TODO: Update User
}
