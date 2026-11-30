
package com.example.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.dto.CourseDto;
import com.example.dto.EnrollmentRequest;
import com.example.dto.EnrollmentResponse;
import com.example.dto.StudentDto;
import com.example.entity.Enrollment;
import com.example.entity.EnrollmentStatus;
import com.example.openfiegn.CourseFeignClient;
import com.example.repo.EnrollmentRepository;
import com.example.service.EnrollmentService;

import feign.FeignException;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentClientService studentClientService;

    @Autowired
    private CourseFeignClient courseFeignClient;

    // 1. Save Enrollment
    @Override
    public EnrollmentResponse saveEnrollment(EnrollmentRequest request) {

        StudentDto student;

        CourseDto course;

        // Verify Student using Circuit Breaker
        student = studentClientService.getStudentById(request.getStudentId());

        // Verify Course using OpenFeign
        try {

            course = courseFeignClient.getCourseById(request.getCourseId());

        } catch (FeignException.NotFound e) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Course does not exist");

        } catch (FeignException e) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE, "Course Service is unavailable");
        }

        // Check Student
        if (student == null || student.getStudentId() == null) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Student does not exist");
        }

        // Check Course
        if (course == null || course.getCourseId() == null) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Course does not exist");
        }

        // Check Course Active Status
        if (!Boolean.TRUE.equals(course.getActive())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Course is inactive");
        }

        // Check Duplicate Enrollment
        boolean exists = enrollmentRepository.existsByStudentIdAndCourseIdAndStatus(
                request.getStudentId(),
                request.getCourseId(),
                EnrollmentStatus.ENROLLED);

        if (exists) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Student is already enrolled in this course");
        }

        // Create Enrollment
        Enrollment enrollment = new Enrollment();

        enrollment.setStudentId(request.getStudentId());

        enrollment.setCourseId(request.getCourseId());

        enrollment.setEnrollmentDate(LocalDate.now());

        enrollment.setStatus(EnrollmentStatus.ENROLLED);

        // Save into Enrollment Database
        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

        // Return Response
        return new EnrollmentResponse(
                savedEnrollment.getEnrollmentId(),
                savedEnrollment.getStudentId(),
                savedEnrollment.getCourseId(),
                savedEnrollment.getEnrollmentDate(),
                savedEnrollment.getStatus(),
                "Student enrolled successfully");
    }

    // 2. Get All Enrollments
    @Override
    public List<Enrollment> getAllEnrollments() {

        return enrollmentRepository.findAll();
    }

    // 3. Get Enrollment By ID
    @Override
    public Enrollment getEnrollmentById(Long id) {

        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Enrollment not found: " + id));
    }

    // 4. Get Enrollments By Student ID
    @Override
    public List<Enrollment> getEnrollmentsByStudentId(Long studentId) {

        return enrollmentRepository.findByStudentId(studentId);
    }

    // 5. Get Enrollments By Course ID
    @Override
    public List<Enrollment> getEnrollmentsByCourseId(Long courseId) {

        return enrollmentRepository.findByCourseId(courseId);
    }

    // 6. Cancel Enrollment
    @Override
    public EnrollmentResponse cancelEnrollment(Long id) {

        Enrollment enrollment = getEnrollmentById(id);

        if (enrollment.getStatus() == EnrollmentStatus.CANCELLED) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Enrollment is already cancelled");
        }

        enrollment.setStatus(EnrollmentStatus.CANCELLED);

        Enrollment updatedEnrollment = enrollmentRepository.save(enrollment);

        return new EnrollmentResponse(
                updatedEnrollment.getEnrollmentId(),
                updatedEnrollment.getStudentId(),
                updatedEnrollment.getCourseId(),
                updatedEnrollment.getEnrollmentDate(),
                updatedEnrollment.getStatus(),
                "Enrollment cancelled successfully");
    }
}
