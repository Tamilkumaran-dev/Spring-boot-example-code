package com.example.JWTDemo.service;


import com.example.JWTDemo.Dto.LoginDto;
import com.example.JWTDemo.Dto.UserWithJwt;
import com.example.JWTDemo.models.UserModel;
import com.example.JWTDemo.repository.UserRepo;
import com.example.JWTDemo.utils.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UserService {

    private UserRepo userRepo;
    private PasswordEncoder passwordEncoder;
    private JwtUtil jwtUtil;

    public UserModel registerUser(UserModel userModel){

        UserModel returnUser = new UserModel(401L,"","User is allready exist","");

        Optional<UserModel> ExistingUser = userRepo.findByEmail(userModel.getEmail());
        if(!(ExistingUser.isEmpty())) {
            System.out.println("User is allready exist");
        }
        else {
            String passwordEncrypted = passwordEncoder.encode(userModel.getPassword());
            userModel.setPassword(passwordEncrypted);
            returnUser = userRepo.save(userModel);
        }
        return returnUser;
    }


    public UserWithJwt login(LoginDto loginData){

        Optional<UserModel> existingUser = userRepo.findByEmail(loginData.getUserName());

        if(existingUser.isEmpty()){
            return new UserWithJwt(new UserModel(),"No user exist");
        }
        else{
            UserModel user = existingUser.get();
            if(!(passwordEncoder.matches(loginData.getPassword(),user.getPassword()))){
                return new UserWithJwt(new UserModel(),"password is incurrect");
            }
            else {
                String token = jwtUtil.generateToken(loginData.getUserName());
                return new UserWithJwt(user,token);
            }

        }

    }

}
