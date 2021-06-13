package com.itsMicah.app.exceptions;

public class GenericErrorException extends RuntimeException {
    public GenericErrorException(Exception error) {
        super(String.format("Server error brah", error));
    }
}