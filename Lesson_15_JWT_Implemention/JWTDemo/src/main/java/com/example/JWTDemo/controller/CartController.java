package com.example.JWTDemo.controller;


import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/Cart")
public class CartController {

    @GetMapping("")
    public String allCartItems(){
        return "No items";
    }

    @PostMapping("/removeItem")
    public String removeItem(){
        return "Item removed";
    }

}
