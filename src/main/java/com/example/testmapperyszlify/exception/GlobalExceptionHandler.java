package com.example.testmapperyszlify.exception;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionDto ResourceNotFoundException(ResourceNotFoundException exception){
        return new ExceptionDto(exception.getMessage());
    }

    @ExceptionHandler(DateResourceException.class)
    @ResponseStatus(HttpStatus.ALREADY_REPORTED)
    public ExceptionDto DateResourceException(DateResourceException exception){
        throw new DateResourceException(exception.getMessage());
    }

    @ExceptionHandler(ExceedingResourceException.class)
    @ResponseStatus(HttpStatus.ALREADY_REPORTED)
    public ExceptionDto ExceedingResourceException(ExceedingResourceException exception){
        throw new ExceedingResourceException(exception.getMessage());
    }

    @ExceptionHandler(UniqueConstraintViolationException.class)
    @ResponseStatus(HttpStatus.ALREADY_REPORTED)
    public ExceptionDto UniqueConstraintViolationException(UniqueConstraintViolationException exception){
        throw new UniqueConstraintViolationException(exception.getMessage());
    }

}
