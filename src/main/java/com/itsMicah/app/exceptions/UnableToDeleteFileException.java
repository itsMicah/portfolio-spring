package com.itsMicah.app.exceptions;

public class UnableToDeleteFileException extends RuntimeException {
    public UnableToDeleteFileException() {
        super(String.format("Unable to delete file"));
    }
}