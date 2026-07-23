package com.abid.BankingSystem.Controller;

import com.abid.BankingSystem.Entity.User;
import com.abid.BankingSystem.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class UserController {

    @Autowired
    private UserService userservice;

    @GetMapping("user")
    public ResponseEntity<List<User>> getAllUser() {

        return new ResponseEntity(userservice.getAllUser(), HttpStatus.OK);
    }


    @GetMapping("user/{id}")
    public ResponseEntity<User> getUserById(@PathVariable long id) {

        User user = userservice.getUserById(id);

        if (user != null) {
            return new ResponseEntity<>(user, HttpStatus.OK);
        } else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @PostMapping("user")
    public ResponseEntity<?> postUser(@RequestBody User user) {

        try {
            User postUser = userservice.postUser(user);
            return new ResponseEntity<>(postUser, HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PutMapping("user/{id}")
    public ResponseEntity <?> updateUser(@PathVariable long id, @RequestBody User user){

        User updateUser = userservice.updateUser(id, user);

        if (updateUser != null) {
            return new ResponseEntity<>(updateUser, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

        }
   }



@DeleteMapping("user/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable long id) {

    User user = userservice.getUserById(id);

        if (user != null) {
         userservice.deleteUserByid(id);
        return new ResponseEntity<>("Deleted", HttpStatus.OK);
        } else {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

      }
    }
 }




