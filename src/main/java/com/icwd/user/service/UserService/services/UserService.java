package com.icwd.user.service.UserService.services;

import com.icwd.user.service.UserService.entities.User;

import java.util.List;

public interface UserService {

    User saveUser(User user);

    List<User> getAllUsers();

    User getUserById(String userId);

    void deleteUserById(String userId);

    User updateUser(String userId, User user);

}
