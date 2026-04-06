package com.example.exception;

public class MovieIdNotFoundException extends RuntimeException{
    public MovieIdNotFoundException(String message){
        super(message);
    }
}
