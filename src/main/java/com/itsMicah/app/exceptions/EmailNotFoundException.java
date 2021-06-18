package com.itsMicah.app.exceptions;

public class EmailNotFoundException extends RuntimeException {
    public EmailNotFoundException(Long id) {
        super(String.format("Email with Id %d not found", id));
    }
}