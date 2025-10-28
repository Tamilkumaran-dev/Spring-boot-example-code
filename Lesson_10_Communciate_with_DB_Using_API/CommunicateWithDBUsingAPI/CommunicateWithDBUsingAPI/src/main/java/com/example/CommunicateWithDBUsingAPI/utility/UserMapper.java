package com.example.CommunicateWithDBUsingAPI.utility;

import com.example.CommunicateWithDBUsingAPI.Entity.User;
import com.example.CommunicateWithDBUsingAPI.dto.UserDto;

public class UserMapper {

    public static User dtoToUser(UserDto userDto){
        return new User(userDto.getId(),userDto.getName(),null);
    }

    public static UserDto userToDto (User user){
        return new UserDto(user.getId(),user.getName());
    }

}
