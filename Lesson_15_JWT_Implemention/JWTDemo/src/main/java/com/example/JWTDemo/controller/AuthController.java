package com.example.JWTDemo.controller;


import com.example.JWTDemo.Dto.LoginDto;
import com.example.JWTDemo.Dto.UserWithJwt;
import com.example.JWTDemo.models.UserModel;
import com.example.JWTDemo.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserModel> registerUser(@RequestBody UserModel userModel){

        UserModel savedUser = userService.registerUser(userModel);

        return new ResponseEntity<>(savedUser,HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<UserWithJwt> login(@RequestBody LoginDto loginData){
        UserWithJwt userWithJwt  = userService.login(loginData);
        return new ResponseEntity<>(userWithJwt, HttpStatus.OK);
    }


}
