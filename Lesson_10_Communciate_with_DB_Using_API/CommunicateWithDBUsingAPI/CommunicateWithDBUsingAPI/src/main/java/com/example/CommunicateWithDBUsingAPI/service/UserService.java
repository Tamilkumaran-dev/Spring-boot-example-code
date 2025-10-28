package com.example.CommunicateWithDBUsingAPI.service;

import com.example.CommunicateWithDBUsingAPI.Entity.User;
import com.example.CommunicateWithDBUsingAPI.dto.FullUserDto;
import com.example.CommunicateWithDBUsingAPI.dto.UserDto;
import com.example.CommunicateWithDBUsingAPI.exceptions.DataNotFoundException;
import com.example.CommunicateWithDBUsingAPI.exceptions.UserAllreadyExistException;
import com.example.CommunicateWithDBUsingAPI.repository.UserRepo;
import com.example.CommunicateWithDBUsingAPI.utility.UserMapper;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@AllArgsConstructor
public class UserService implements UserServiceInterface{

    private UserRepo userRepo;
    private ModelMapper modelMapper;

    public User createUser(User user){
        Optional<User> fetchUser = userRepo.findByEmail(user.getEmail());

        if (fetchUser.isPresent()) {
            throw new UserAllreadyExistException(user.getEmail());
        }

        return userRepo.save(user);
    }

    @Override
    public UserDto getUserById(Integer id) {
        User user = userRepo.findById(id).get();
        UserDto userDto = modelMapper.map(user,UserDto.class);
        return userDto;
    }

    @Override
    public UserDto getUserByEmail(String email) {

        Optional<User> user = userRepo.findByEmail(email);

        if(user.isEmpty()){
            throw new DataNotFoundException("Email is not found");
        }
        else{
            return modelMapper.map(user,UserDto.class);
        }


    }


    @Override
    public List<UserDto> getAllUsers() {
        List<User> list = userRepo.findAll();

        return list.stream().map((user)->modelMapper.map(user,UserDto.class)).toList();
    }

    @Override
    public UserDto updateUser(Integer id, UserDto userDto) {

        User isExeist = userRepo.findById(id).get();
        if(isExeist != null){
            isExeist.setName(userDto.getName());
        }
        User updated = userRepo.save(isExeist);
        UserDto returnValue = UserMapper.userToDto(updated);
        return returnValue;
    }

    @Override
    public String deleteUser(Integer id) {

        userRepo.deleteById(id);

        return "delete the data";
    }

}
