package com.app.matrimony.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(AlreadyExistsException.class)
    @ResponseStatus(HttpStatus.ALREADY_REPORTED)
    public @ResponseBody ErrorResponse HandleException(AlreadyExistsException ex){
        return new ErrorResponse(HttpStatus.ALREADY_REPORTED.value(), ex.getMessage());
    }
    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public @ResponseBody ErrorResponse HandleException(NotFoundException ex){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(),ex.getMessage());
    }
    @ExceptionHandler(BadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public @ResponseBody ErrorResponse HandleException(BadRequestException ex){
        return new ErrorResponse(HttpStatus.BAD_REQUEST.value(),ex.getMessage());
    }
    @ExceptionHandler(ImageException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public @ResponseBody ErrorResponse HandleException(ImageException ex){
        return new ErrorResponse(HttpStatus.BAD_REQUEST.value(),ex.getMessage());
    }
}
