package com.mansvi.smartinventorymanagement.controller;

import com.mansvi.smartinventorymanagement.entity.User;
import com.mansvi.smartinventorymanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {

        return userService.registerUser(user);

    }
    @GetMapping("/profile")
    public String profile() {
        return "Welcome! You are authenticated.";
    }
}