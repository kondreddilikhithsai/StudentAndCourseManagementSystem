package com.example.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseDto {

    private Long courseId;

    private String courseName;

    private String courseDescription;

    private BigDecimal courseFee;

    private Integer duration;

    private String technology;

    private Boolean active;
}