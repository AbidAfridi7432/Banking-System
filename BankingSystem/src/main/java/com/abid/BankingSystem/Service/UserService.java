package com.abid.BankingSystem.Service;

import com.abid.BankingSystem.Entity.User;
import com.abid.BankingSystem.Repoistory.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;


    public Object getAllUser() {
        return userRepo.findAll();
    }

    public User getUserById(@PathVariable  long id) {
        return userRepo.findById(id).orElse(null);
    }

    public User postUser(@RequestBody User user) {
        return userRepo.save(user);
    }


    public User updateUser(long id, User user) {

        User existingUser = userRepo.findById(id).orElse(null);

        if (existingUser != null) {

            existingUser.setUsername(user.getUsername());
            existingUser.setPassword(user.getPassword());
            existingUser.setEmail(user.getEmail());
            existingUser.setRole(user.getRole());
            existingUser.setEnabled(user.isEnabled());

            return userRepo.save(existingUser);
        }

        return null;
    }


    public void deleteUserByid(long id) {

        userRepo.deleteById(id);
    }
}
