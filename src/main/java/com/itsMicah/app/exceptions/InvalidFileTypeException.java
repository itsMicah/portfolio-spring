package com.itsMicah.app.exceptions;

public class InvalidFileTypeException extends RuntimeException {
    public InvalidFileTypeException() {
        super(String.format("File type not supported"));
    }
}