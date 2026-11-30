package com.example.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.dto.CourseRequest;
import com.example.dto.CourseResponse;
import com.example.service.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // Create course
    @PostMapping
    public ResponseEntity<CourseResponse> saveCourse(
            @Valid @RequestBody CourseRequest request) {

        CourseResponse response = courseService.saveCourse(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get all courses
    @GetMapping
    public ResponseEntity<List<CourseResponse>> getAllCourses() {

        return ResponseEntity.ok(courseService.getAllCourses());
    }

    // Get course by ID
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getCourseById(
            @PathVariable Long id) {

        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    // Update course
    @PutMapping("/{id}")
    public ResponseEntity<CourseResponse> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody CourseRequest request) {

        return ResponseEntity.ok(
                courseService.updateCourse(id, request));
    }

    // Delete course
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {

        courseService.deleteCourse(id);

        return ResponseEntity.ok("Course deleted successfully");
    }

    // Search by course name
    @GetMapping("/search/name")
    public ResponseEntity<List<CourseResponse>> searchByCourseName(
            @RequestParam String name) {

        return ResponseEntity.ok(
                courseService.searchByCourseName(name));
    }

    // Search by technology
    @GetMapping("/technology/{name}")
    public ResponseEntity<List<CourseResponse>> searchByTechnology(
            @PathVariable("name") String technology) {

        return ResponseEntity.ok(
                courseService.searchByTechnology(technology));
    }

    // Activate course
    @PutMapping("/{id}/activate")
    public ResponseEntity<CourseResponse> activateCourse(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                courseService.activateCourse(id));
    }

    // Deactivate course
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<CourseResponse> deactivateCourse(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                courseService.deactivateCourse(id));
    }
}