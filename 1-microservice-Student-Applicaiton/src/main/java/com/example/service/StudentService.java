package com.example.service;

import java.util.List;

import com.example.dto.StudentRequest;
import com.example.dto.StudentResponse;

public interface StudentService {

    StudentResponse saveStudent(StudentRequest request);

    List<StudentResponse> getAllStudents();

    StudentResponse getStudentById(Long id);

    StudentResponse updateStudent(Long id, StudentRequest request);

    void deleteStudent(Long id);

    List<StudentResponse> searchByName(String name);

    List<StudentResponse> searchByEmail(String email);
}