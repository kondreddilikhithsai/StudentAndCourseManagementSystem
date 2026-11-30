package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDto {

    private Long studentId;

    private String studentName;

    private String email;

    private String mobileNumber;

    private String address;

    private String qualification;
}