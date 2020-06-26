package com.itsMicah.app.exceptions;

public class SlideshowNotFoundException  extends RuntimeException {
    public SlideshowNotFoundException(Long id) {
        super(String.format("Slideshow with Id %d not found", id));
    }

    public SlideshowNotFoundException(String name) {
        super(String.format("Slideshow with name %s not found", name));
    }
}