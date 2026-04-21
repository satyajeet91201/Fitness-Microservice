package com.fitness.userservice.error;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalErrorHandler {

    @ExceptionHandler(RuntimeException.class)
    public ApiErrorResponse runtimeException(RuntimeException ex){
        return new ApiErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ApiErrorResponse finalBossException(Exception ex){
        return new ApiErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
