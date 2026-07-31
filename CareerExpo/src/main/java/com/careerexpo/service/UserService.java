package com.careerexpo.service;

import com.careerexpo.dao.UserDAO;
import com.careerexpo.model.User;

public class UserService {

    private final UserDAO userDAO = new UserDAO();

    // Login
    public User login(String username, String password) {
        return userDAO.login(username, password);
    }

    // Add User
    public boolean addUser(User user) {
        return userDAO.addUser(user);
    }

    // Find User by Username
    public User getUserByUsername(String username) {
        return userDAO.getUserByUsername(username);
    }

    // Update Password
    public boolean updatePassword(int userId, String newPassword) {
        return userDAO.updatePassword(userId, newPassword);
    }

    // Delete User
    public boolean deleteUser(int userId) {
        return userDAO.deleteUser(userId);
    }

}