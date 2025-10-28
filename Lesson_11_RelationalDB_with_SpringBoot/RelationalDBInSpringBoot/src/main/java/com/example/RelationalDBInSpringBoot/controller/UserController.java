package com.example.RelationalDBInSpringBoot.controller;

import com.example.RelationalDBInSpringBoot.entity.User;
import com.example.RelationalDBInSpringBoot.service.UserService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@AllArgsConstructor
@Data
@RestController
@RequestMapping("/user")
public class UserController{

 private UserService userService;

 @PostMapping("/adduser")
  public ResponseEntity<User> addNewUser(@RequestBody User user){
     System.out.println(user.getUserBio().getAge());
    User returnUser = userService.addNewUser(user);
     return new ResponseEntity<>(returnUser, HttpStatus.CREATED);
 }

@GetMapping("/getAllUser")
public ResponseEntity<List<User>> getAllUser(){
     return new ResponseEntity<>(userService.GetAllUser(),HttpStatus.OK);
}

}
