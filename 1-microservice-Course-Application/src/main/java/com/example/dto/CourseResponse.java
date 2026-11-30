package com.example.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class CourseResponse {

    private Long courseId;
    private String courseName;
    private String courseDescription;
    private BigDecimal courseFee;
    private Integer duration;
    private String technology;
    private Boolean active;
}