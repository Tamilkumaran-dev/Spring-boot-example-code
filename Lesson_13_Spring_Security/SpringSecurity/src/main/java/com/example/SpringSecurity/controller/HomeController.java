package com.example.SpringSecurity.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {


    @GetMapping("/")
    public String HomePage(){
        return "Hello world";
    }

    @GetMapping("/Product")
    public String ProdutPage(){
        return "product Page";
    }

    @GetMapping("/admin/dash")
    public String adminDashBoard(){
        return "Admin Dashboard";
    }
}
