package org.example.lab5.exceptions;

public class DuplicateEmailException extends RuntimeException{
    public DuplicateEmailException(String message) {
        super("This email is already exist: " + message);
    }
}
