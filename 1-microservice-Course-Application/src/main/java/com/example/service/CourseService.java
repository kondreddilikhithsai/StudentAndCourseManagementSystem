package com.example.service;

import java.util.List;

import com.example.dto.CourseRequest;
import com.example.dto.CourseResponse;

public interface CourseService {

    CourseResponse saveCourse(CourseRequest request);

    List<CourseResponse> getAllCourses();

    CourseResponse getCourseById(Long id);

    CourseResponse updateCourse(Long id, CourseRequest request);

    void deleteCourse(Long id);

    List<CourseResponse> searchByCourseName(String courseName);

    List<CourseResponse> searchByTechnology(String technology);

    CourseResponse activateCourse(Long id);

    CourseResponse deactivateCourse(Long id);
}