package com.example.Reactspring.Exceptions;

public class UserNotFoundException extends RuntimeException
{
    public UserNotFoundException(Long id)
    {
        super("Could not found ");
    }
}
