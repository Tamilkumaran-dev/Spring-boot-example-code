package com.example.CommunicateWithDBUsingAPI.exceptions;


import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(DataNotFoundException.class)
    public ResponseEntity<ExceptionDetails> DataNotFoundException(DataNotFoundException exception, WebRequest webRequest){
        ExceptionDetails exceptionDetails = new ExceptionDetails(
                LocalDateTime.now(),
                exception.getMessage(),
                webRequest.getDescription(false),
                "NOT FOUND"
        );

        return new ResponseEntity<>(exceptionDetails, HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(UserAllreadyExistException.class)
    public ResponseEntity<Map<String,String>> userAllreadyExist(UserAllreadyExistException exception){
        Map<String,String> returnException = new HashMap<>();
        returnException.put("message",exception.getMessage());

        return new ResponseEntity<>(returnException,HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionDetails> defaultException(Exception exception,WebRequest webRequest){
        ExceptionDetails exceptionDetails = new ExceptionDetails(
                LocalDateTime.now(),
                exception.getMessage(),
                webRequest.getDescription(false),
                "INTERNAL SERVER ERRORRRRR"
        );

        return new ResponseEntity<>(exceptionDetails,HttpStatus.INTERNAL_SERVER_ERROR);

    }

    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {

        Map<String,String> exceptionCause = new HashMap<>();

        List<ObjectError> objectError = ex.getAllErrors();

        for(ObjectError ob : objectError){
            FieldError fieldError = (FieldError) ob;
            exceptionCause.put(fieldError.getField(),ob.getDefaultMessage());
         }

        return new ResponseEntity<>(exceptionCause,HttpStatus.BAD_REQUEST);
    }

}
