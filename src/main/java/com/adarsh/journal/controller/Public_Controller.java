package com.adarsh.journal.controller;

import com.adarsh.journal.Entity.User;
import com.adarsh.journal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class Public_Controller {
    @Autowired
    private UserService userService;

    @GetMapping("/health-check")
    private String healthCheck(){
        return "OK";
    }

    @PostMapping("/create-user")
    public void createUser(@RequestBody User user){
        userService.saveNewUser(user);
    }
}