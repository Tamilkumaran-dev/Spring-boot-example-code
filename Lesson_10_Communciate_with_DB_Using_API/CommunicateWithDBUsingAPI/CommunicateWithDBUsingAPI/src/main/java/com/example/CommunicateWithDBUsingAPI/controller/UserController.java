package com.example.CommunicateWithDBUsingAPI.controller;

import com.example.CommunicateWithDBUsingAPI.Entity.User;
import com.example.CommunicateWithDBUsingAPI.dto.FullUserDto;
import com.example.CommunicateWithDBUsingAPI.dto.UserDto;
import com.example.CommunicateWithDBUsingAPI.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(
        "http://localhost:5173/"
        )
@AllArgsConstructor
@RequestMapping("/user")
@Tag(name = "Curd Controller",
    description = "To we have use create,get,update and delete operation")
public class UserController {

    private UserService userService;

    @Operation(
            summary = "this endpoint is used to create user",
            description = "Used to add data to the database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "the user is created"
    )
    @PostMapping("/addUser")
    public ResponseEntity<User> addData(@RequestBody @Valid User user){
        User returnUser = userService.createUser(user);
        return new ResponseEntity<>(returnUser, HttpStatus.CREATED);
    }

    @Operation(
            summary = "this endpoint is used to create user",
            description = "Used to add data to the database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "the user is created"
    )
    @GetMapping("/findById")
    public ResponseEntity<UserDto> findUserById(@RequestParam int Id){
        UserDto user = userService.getUserById(Id);
        return new ResponseEntity<>(user,HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<UserDto>> getAllUsers(){
        List<UserDto> users = userService.getAllUsers();
        return new ResponseEntity<>(users,HttpStatus.OK);
    }

    @PostMapping("/updateUser")
    public ResponseEntity<UserDto> updateUser(@RequestParam int Id,@RequestBody @Valid UserDto user){
        return new ResponseEntity<>(userService.updateUser(Id,user),HttpStatus.OK);
    }

    @DeleteMapping("/deleteUser")
    public ResponseEntity<Map<String,String>> deleteUser(@RequestParam int Id){
        String message = userService.deleteUser(Id);
        Map<String,String> returnMessage = new HashMap<>();
        returnMessage.put("message",message);
        return new ResponseEntity<>(returnMessage,HttpStatus.OK);
    }

    @GetMapping("/findByEmail/{email}")
    public ResponseEntity<UserDto> findByEmail(@PathVariable("email") String email){
        return new ResponseEntity<>(userService.getUserByEmail(email),HttpStatus.OK);
    }
}
