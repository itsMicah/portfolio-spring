package com.itsMicah.app.exceptions;

public class FileNotFoundException extends RuntimeException {
    public FileNotFoundException(Long id) {
        super(String.format("File with Id %d not found", id));
    }
}