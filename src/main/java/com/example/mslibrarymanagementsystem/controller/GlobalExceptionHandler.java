package com.example.mslibrarymanagementsystem.controller;

import com.example.mslibrarymanagementsystem.exception.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

import static com.example.mslibrarymanagementsystem.constants.ExceptionCodes.*;
import static org.springframework.http.HttpStatus.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse exceptionHandle(BookNotFoundException exception){
        return new ExceptionResponse(BOOK_NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(AuthorNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse exceptionHandle(AuthorNotFoundException exception){
        return new ExceptionResponse(AUTHOR_NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(MemberNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse exceptionHandle(MemberNotFoundException exception){
        return new ExceptionResponse(MEMBER_NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(BAD_REQUEST)
    public Map<String, String> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
        return errors;
    }

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse exceptionHandle(UserNotFoundException exception){
        return new ExceptionResponse(USER_NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(BadCredentialsException.class)
    @ResponseStatus(UNAUTHORIZED)
    public ExceptionResponse exceptionHandle(BadCredentialsException exception){
        return new ExceptionResponse(INVALID_EMAIL_OR_PASSWORD, exception.getMessage());
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    @ResponseStatus(CONFLICT)
    public ExceptionResponse exceptionHandle(UserAlreadyExistsException exception){
        return new ExceptionResponse(EMAIL_ALREADY_EXISTS, exception.getMessage());
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    @ResponseStatus(CREATED)
    public ExceptionResponse exceptionHandle(CategoryNotFoundException exception){
        return new ExceptionResponse(CATEGORY_NOT_FOUND, exception.getMessage());
    }
}
