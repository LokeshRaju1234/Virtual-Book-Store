package com.virtualstore.virtualbookstore.exception;

public class EmailAlreadyExistsException extends RuntimeException{
    public EmailAlreadyExistsException(String message)
    {
        super("Email already exists");
    }
}
