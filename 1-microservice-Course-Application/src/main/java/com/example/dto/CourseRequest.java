package com.example.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class CourseRequest {

    @NotBlank(message = "Course name is required")
    @Size(max = 150, message = "Course name must not exceed 150 characters")
    private String courseName;

    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String courseDescription;

    @NotNull(message = "Course fee is required")
    @DecimalMin(value = "0.0", inclusive = true,
            message = "Course fee cannot be negative")
    private BigDecimal courseFee;

    @NotNull(message = "Duration is required")
    @Positive(message = "Duration must be greater than zero")
    private Integer duration;

    @NotBlank(message = "Technology is required")
    private String technology;
}