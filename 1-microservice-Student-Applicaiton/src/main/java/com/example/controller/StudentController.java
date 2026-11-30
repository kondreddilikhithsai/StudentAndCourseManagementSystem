package com.example.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.dto.StudentRequest;
import com.example.dto.StudentResponse;
import com.example.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Create student
    @PostMapping
    public ResponseEntity<StudentResponse> saveStudent(
            @Valid @RequestBody StudentRequest request) {

        StudentResponse response = studentService.saveStudent(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get all students
    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents() {

        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequest request) {

        return ResponseEntity.ok(studentService.updateStudent(id, request));
    }

    // Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return ResponseEntity.ok("Student deleted successfully");
    }

    // Search by name
    @GetMapping("/search/name")
    public ResponseEntity<List<StudentResponse>> searchByName(
            @RequestParam String name) {

        return ResponseEntity.ok(studentService.searchByName(name));
    }

    // Search by email
    @GetMapping("/search/email")
    public ResponseEntity<List<StudentResponse>> searchByEmail(
            @RequestParam String email) {

        return ResponseEntity.ok(studentService.searchByEmail(email));
    }
}