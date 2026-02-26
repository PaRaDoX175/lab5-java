package org.example.lab5.exceptions;

public class NotFoundException extends RuntimeException{
    public NotFoundException(String message) {
        super("This entity was not found: " + message);
    }
}
