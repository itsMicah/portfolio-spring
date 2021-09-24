package com.itsMicah.app.controllers;

import com.itsMicah.app.exceptions.*;
import com.itsMicah.app.domain.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class ExceptionHandlerController extends ResponseEntityExceptionHandler {

    @ExceptionHandler(PostNotFoundException.class)
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    @ResponseBody
    public ErrorResponse handlePostNotFoundException(PostNotFoundException exception) {
        return new ErrorResponse(404, exception.getMessage());
    }

    @ExceptionHandler(TagNotFoundException.class)
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    @ResponseBody
    public ErrorResponse handleTagNotFoundException(TagNotFoundException exception) {
        return new ErrorResponse(404, exception.getMessage());
    }

    @ExceptionHandler(FileNotFoundException.class)
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    @ResponseBody
    public ErrorResponse handleFileNotFoundException(FileNotFoundException exception) {
        return new ErrorResponse(404, exception.getMessage());
    }

    @ExceptionHandler(EventNotFoundException.class)
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    @ResponseBody
    public ErrorResponse handleEventNotFoundException(EventNotFoundException exception) {
        return new ErrorResponse(404, exception.getMessage());
    }

    @ExceptionHandler(SlideshowNotFoundException.class)
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    @ResponseBody
    public ErrorResponse handleSlideshowNotFoundException(SlideshowNotFoundException exception) {
        return new ErrorResponse(404, exception.getMessage());
    }

    @ExceptionHandler(SlideNotFoundException.class)
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    @ResponseBody
    public ErrorResponse handleSlideshowNotFoundException(SlideNotFoundException exception) {
        return new ErrorResponse(404, exception.getMessage());
    }

    @ExceptionHandler(InvalidFileTypeException.class)
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    @ResponseBody
    public ErrorResponse handleInvalidFileTypeException(InvalidFileTypeException exception) {
        return new ErrorResponse(400, exception.getMessage());
    }

    @ExceptionHandler(InvalidFilePathException.class)
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ErrorResponse handleInvalidFilePathException(InvalidFilePathException exception) {
        return new ErrorResponse(400, exception.getMessage());
    }

    @ExceptionHandler(UnableToDeleteFileException.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public ErrorResponse handleUnableToDeleteFileException(UnableToDeleteFileException exception) {
        return new ErrorResponse(400, exception.getMessage());
    }

    @ExceptionHandler(GenericErrorException.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public ErrorResponse handleGenericErrorException(GenericErrorException exception) {
        return new ErrorResponse(500, exception.getMessage());
    }

    @ExceptionHandler(EmailNotFoundException.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public ErrorResponse handleEmailNotFoundException(EmailNotFoundException exception) {
        return new ErrorResponse(404, exception.getMessage());
    }
}