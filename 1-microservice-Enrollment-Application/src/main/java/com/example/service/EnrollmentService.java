package com.example.service;

import java.util.List;

import com.example.dto.EnrollmentRequest;
import com.example.dto.EnrollmentResponse;
import com.example.entity.Enrollment;

public interface EnrollmentService {

	EnrollmentResponse saveEnrollment(EnrollmentRequest request);

	List<Enrollment> getAllEnrollments();

	Enrollment getEnrollmentById(Long id);

	List<Enrollment> getEnrollmentsByStudentId(Long studentId);

	List<Enrollment> getEnrollmentsByCourseId(Long courseId);

	EnrollmentResponse cancelEnrollment(Long id);
}