package com.itsMicah.app.exceptions;

public class SlideNotFoundException extends RuntimeException {
    public SlideNotFoundException(Long id) {
        super(String.format("Slide with Id %d not found", id));
    }
}