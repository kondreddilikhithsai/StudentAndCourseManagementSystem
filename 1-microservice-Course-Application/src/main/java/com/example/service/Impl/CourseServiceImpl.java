package com.example.service.Impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.dto.CourseRequest;
import com.example.dto.CourseResponse;
import com.example.entity.Course;
import com.example.repo.CourseRepository;
import com.example.service.CourseService;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // Create course
    @Override
    public CourseResponse saveCourse(CourseRequest request) {

        Course course = new Course();

        BeanUtils.copyProperties(request, course);

        course.setActive(true);

        Course savedCourse = courseRepository.save(course);

        return convertToResponse(savedCourse);
    }

    // Get all courses
    @Override
    public List<CourseResponse> getAllCourses() {

        List<Course> courses = courseRepository.findAll();

        List<CourseResponse> responses = new ArrayList<>();

        for (Course course : courses) {
            responses.add(convertToResponse(course));
        }

        return responses;
    }

    // Get course by ID
    @Override
    public CourseResponse getCourseById(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Course not found with ID: " + id));

        return convertToResponse(course);
    }

    // Update course
    @Override
    public CourseResponse updateCourse(Long id, CourseRequest request) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Course not found with ID: " + id));

        BeanUtils.copyProperties(request, course);

        Course updatedCourse = courseRepository.save(course);

        return convertToResponse(updatedCourse);
    }

    // Delete course
    @Override
    public void deleteCourse(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Course not found with ID: " + id));

        courseRepository.delete(course);
    }

    // Search by course name
    @Override
    public List<CourseResponse> searchByCourseName(String courseName) {

        List<Course> courses =
                courseRepository.findByCourseNameContainingIgnoreCase(courseName);

        List<CourseResponse> responses = new ArrayList<>();

        for (Course course : courses) {
            responses.add(convertToResponse(course));
        }

        return responses;
    }

    // Search by technology
    @Override
    public List<CourseResponse> searchByTechnology(String technology) {

        List<Course> courses =
                courseRepository.findByTechnologyContainingIgnoreCase(technology);

        List<CourseResponse> responses = new ArrayList<>();

        for (Course course : courses) {
            responses.add(convertToResponse(course));
        }

        return responses;
    }

    // Activate course
    @Override
    public CourseResponse activateCourse(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Course not found with ID: " + id));

        course.setActive(true);

        Course updatedCourse = courseRepository.save(course);

        return convertToResponse(updatedCourse);
    }

    // Deactivate course
    @Override
    public CourseResponse deactivateCourse(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Course not found with ID: " + id));

        course.setActive(false);

        Course updatedCourse = courseRepository.save(course);

        return convertToResponse(updatedCourse);
    }

    // Convert Entity to Response DTO
    private CourseResponse convertToResponse(Course course) {

        CourseResponse response = new CourseResponse();

        BeanUtils.copyProperties(course, response);

        return response;
    }
}