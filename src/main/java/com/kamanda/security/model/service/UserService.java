package com.kamanda.security.model.service;

import com.kamanda.security.model.dao.UserRepository;
import com.kamanda.security.model.domain.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    public User findUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User updateUser(Long id, User user) {
        User existingUser = userRepository.findById(id).orElse(null);
        if (existingUser != null) {
            // Update the existing user with new data

            existingUser.setUsername(user.getUsername());
            existingUser.setEmail(user.getEmail());
            existingUser.setEmail(user.getAddress());
            return userRepository.save(existingUser);
        }
        return null; // or throw an exception
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}