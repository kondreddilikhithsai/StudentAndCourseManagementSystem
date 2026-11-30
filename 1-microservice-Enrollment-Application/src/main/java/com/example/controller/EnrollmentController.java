package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.EnrollmentRequest;
import com.example.dto.EnrollmentResponse;
import com.example.entity.Enrollment;
import com.example.service.EnrollmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/enrollments")

public class EnrollmentController {
	
    @Autowired
    private EnrollmentService enrollmentService;


    // 1. Create Enrollment
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EnrollmentResponse saveEnrollment(
            @Valid @RequestBody EnrollmentRequest request) {

        return enrollmentService.saveEnrollment(request);
    }


    // 2. Get All Enrollments
    @GetMapping
    public List<Enrollment> getAllEnrollments() {

        return enrollmentService.getAllEnrollments();
    }


    // 3. Get Enrollment By ID
    @GetMapping("/{id}")
    public Enrollment getEnrollmentById(
            @PathVariable Long id) {

        return enrollmentService.getEnrollmentById(id);
    }


    // 4. Get Enrollments By Student ID
    @GetMapping("/student/{id}")
    public List<Enrollment> getEnrollmentsByStudentId(
            @PathVariable Long id) {

        return enrollmentService.getEnrollmentsByStudentId(id);
    }


    // 5. Get Enrollments By Course ID
    @GetMapping("/course/{id}")
    public List<Enrollment> getEnrollmentsByCourseId(
            @PathVariable Long id) {

        return enrollmentService.getEnrollmentsByCourseId(id);
    }


    // 6. Cancel Enrollment
    @PutMapping("/{id}/cancel")
    public EnrollmentResponse cancelEnrollment(
            @PathVariable Long id) {

        return enrollmentService.cancelEnrollment(id);
    }
}