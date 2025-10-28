package com.example.FirstAPI.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstController {

@GetMapping("/")
    public String Helloworld(){
    return "Hello world";
}

}
