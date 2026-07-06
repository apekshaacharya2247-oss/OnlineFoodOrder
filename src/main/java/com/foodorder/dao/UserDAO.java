package com.foodorder.dao;

import com.foodorder.model.User;

public interface UserDAO {

    // Add new user
    int addUser(User user);

    // Login user
    User loginUser(String email, String password);
}