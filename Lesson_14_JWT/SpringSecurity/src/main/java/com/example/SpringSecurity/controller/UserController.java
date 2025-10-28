package com.example.SpringSecurity.controller;


import com.example.SpringSecurity.dto.LoginDto;
import com.example.SpringSecurity.entity.User;
import com.example.SpringSecurity.service.UserService;
import com.example.SpringSecurity.service.UserServiecImpl;

import com.example.SpringSecurity.utils.JwtUtilClass;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class UserController {

    private UserServiecImpl userServiceImpl;
    private AuthenticationManager authenticationManager;
    private JwtUtilClass jwtUtil;

    @PostMapping("/signup")
    public User signup(@RequestBody User user){
        System.out.println(user.getName());
        return userServiceImpl.insertUser(user);
    }

    @PostMapping("/Login")
    public String login(@RequestBody LoginDto login){
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(login.getUsername(),login.getPassword());
        authenticationManager.authenticate(token);
        String jwtToken = jwtUtil.generateToken(login.getUsername());
        return jwtToken;
    }

    @GetMapping("/admin/getAllUser")
    public List<User> getAllUser(){
        return userServiceImpl.getAllUsers();
    }



}
