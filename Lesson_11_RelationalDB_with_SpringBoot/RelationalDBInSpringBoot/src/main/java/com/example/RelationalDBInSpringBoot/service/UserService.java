package com.example.RelationalDBInSpringBoot.service;

import com.example.RelationalDBInSpringBoot.entity.User;
import com.example.RelationalDBInSpringBoot.entity.UserBio;
import com.example.RelationalDBInSpringBoot.repository.UserBioRepo;
import com.example.RelationalDBInSpringBoot.repository.UserRepo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Data
public class UserService {

    private UserRepo userRepo;
    private UserBioRepo userBioRepo;

    public User addNewUser(User user){

        //save the userBio first
        UserBio userBioAfter = userBioRepo.save(user.getUserBio());
        user.setUserBio(userBioAfter);
        //save the user
        return userRepo.save(user);
    }


    public List<User> GetAllUser(){
        return userRepo.findAll();
    }
}
