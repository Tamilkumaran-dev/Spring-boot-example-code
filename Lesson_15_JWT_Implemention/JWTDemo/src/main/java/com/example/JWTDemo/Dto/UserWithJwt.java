package com.example.JWTDemo.Dto;

import com.example.JWTDemo.models.UserModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserWithJwt {

    private UserModel user;
    private String jwttToken;

}
