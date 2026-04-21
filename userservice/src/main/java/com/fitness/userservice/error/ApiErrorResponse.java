package com.fitness.userservice.error;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
public class ApiErrorResponse {
    private String errorMessage;
    private HttpStatus errrorCode;
    private LocalDateTime createdAt;


    public ApiErrorResponse(){
        this.createdAt = LocalDateTime.now();
    }

    public ApiErrorResponse(String errorMessage, HttpStatus errrorCode){
        this();
        this.errorMessage=errorMessage;
        this.errrorCode=errrorCode;
    }
}
