package com.example.CommunicateWithDBUsingAPI.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;


@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class DataNotFoundException extends RuntimeException{

    DataNotFoundException(){}

    public DataNotFoundException(String message){
        super(message);
    }

}
