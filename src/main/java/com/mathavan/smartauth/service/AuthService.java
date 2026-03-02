
package com.mathavan.smartauth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mathavan.smartauth.repository.UserRepository;
import com.mathavan.smartauth.entity.User;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    public String register(User user) {
        repo.save(user);
        return "User Registered Successfully";
    }

    public String login(User user) {
        User existing = repo.findByUsername(user.getUsername());
        if (existing != null && existing.getPassword().equals(user.getPassword())) {
            return "Login Successful";
        }
        return "Invalid Credentials";
    }
}
