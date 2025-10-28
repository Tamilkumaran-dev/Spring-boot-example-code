package com.example.SpringSecurity.controller;


import com.example.SpringSecurity.entity.User;
import com.example.SpringSecurity.service.UserServiecImpl;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class UserController {

    private UserServiecImpl userServiceImpl;

    @PostMapping("/signup")
    public User signup(@RequestBody User user){
        System.out.println(user.getName());
        return userServiceImpl.insertUser(user);
    }


    @GetMapping("/admin/getAllUser")
    public List<User> getAllUser(){
        return userServiceImpl.getAllUsers();
    }



}
