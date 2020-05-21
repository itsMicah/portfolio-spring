package com.itsMicah.app.exceptions;

public class TagNotFoundException extends RuntimeException {
    public TagNotFoundException(Long id) {
        super(String.format("Tag with Id %d not found", id));
    }
}