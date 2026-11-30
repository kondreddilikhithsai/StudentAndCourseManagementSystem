package com.example.dto;

import lombok.Data;

@Data
public class StudentResponse {

    private Long studentId;
    private String studentName;
    private String email;
    private String mobileNumber;
    private String address;
    private String qualification;
}