package com.example.exception;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse {

    private LocalDateTime timestamp;
    private int status;
    private String message;
    private Object errors;
}