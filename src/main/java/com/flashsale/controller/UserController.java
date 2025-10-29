package com.flashsale.controller;

import com.flashsale.model.User;
import com.flashsale.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public User registerNewUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    @GetMapping
    public List<User> viewAllUsers() {
        return userService.getAllUsers();
    }
}