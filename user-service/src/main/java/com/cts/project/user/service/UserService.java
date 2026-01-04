package com.cts.project.user.service;

import com.cts.project.user.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> getAllUsers();

    Optional<User> getUserById(int id);

    boolean createUser(User user);

    User updateUser(int id, User user);

    void deleteUser(int id);

    String authenticateUser(String username, String rawPassword);

    boolean createHotelManager(User user);

    boolean createTravelAgent(User user);

    User findById(Long userId);
}

