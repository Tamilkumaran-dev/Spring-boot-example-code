package com.example.CommunicateWithDBUsingAPI.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.CONFLICT)
public class UserAllreadyExistException extends RuntimeException{

    public UserAllreadyExistException(){}

    public UserAllreadyExistException(String message){
        super(message + "allready used");
    }

}
