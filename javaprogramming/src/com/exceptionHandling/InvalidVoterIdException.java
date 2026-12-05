package com.exceptionHandling;

public class InvalidVoterIdException extends RuntimeException {

    public InvalidVoterIdException(String message) {
        super(message);
    }
}
