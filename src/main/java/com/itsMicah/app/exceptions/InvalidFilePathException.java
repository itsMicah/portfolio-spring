package com.itsMicah.app.exceptions;

public class InvalidFilePathException extends RuntimeException {
    public InvalidFilePathException(String path) {
        super(String.format("Error creating file with path %s", path));
    }
}