package com.abid.BankingSystem.Service;

import com.abid.BankingSystem.Entity.User;
import com.abid.BankingSystem.Repoistory.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {

    @Autowired
    private UserRepo userRepo;

    // Register User
    public User register(User user) {

        user.setEnabled(true);

        return userRepo.save(user);
    }

    // Login User
    public boolean login(String username, String password) {

        User user = userRepo.findByUsername(username);

        if (user == null) {
            return false;
        }

        return user.getPassword().equals(password);
    }

    // Get All Users
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // Get User By Id
    public User getUserById(Long id) {

        return userRepo.findById(id).orElse(null);
    }

    // Delete User
    public void deleteUser(Long id) {

        userRepo.deleteById(id);
    }
}
