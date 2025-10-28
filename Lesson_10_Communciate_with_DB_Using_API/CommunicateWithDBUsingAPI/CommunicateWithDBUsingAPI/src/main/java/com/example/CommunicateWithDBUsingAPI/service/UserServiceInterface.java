package com.example.CommunicateWithDBUsingAPI.service;

import com.example.CommunicateWithDBUsingAPI.Entity.User;
import com.example.CommunicateWithDBUsingAPI.dto.FullUserDto;
import com.example.CommunicateWithDBUsingAPI.dto.UserDto;

import java.util.Collection;

public interface UserServiceInterface {

    User createUser(User user);

    UserDto getUserById(Integer id);

    UserDto getUserByEmail(String email);

    Collection<UserDto> getAllUsers();

    UserDto updateUser(Integer id, UserDto user);

    String deleteUser(Integer id);
}
