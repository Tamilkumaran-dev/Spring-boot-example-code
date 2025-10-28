package com.example.SpringSecurity.service;

import com.example.SpringSecurity.entity.User;

import java.util.List;

public interface UserService {

    User insertUser(User user);

    List<User> getAllUsers();




}
