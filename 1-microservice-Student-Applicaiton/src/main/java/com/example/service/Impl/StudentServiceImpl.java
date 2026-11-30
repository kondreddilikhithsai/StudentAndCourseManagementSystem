package com.example.service.Impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.dto.StudentRequest;
import com.example.dto.StudentResponse;
import com.example.entity.Student;
import com.example.repo.StudentRepository;
import com.example.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public StudentResponse saveStudent(StudentRequest request) {

        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists");
        }

        Student student = new Student();

        BeanUtils.copyProperties(request, student);

        Student savedStudent = studentRepository.save(student);

        return convertToResponse(savedStudent);
    }

    @Override
    public List<StudentResponse> getAllStudents() {

        List<Student> students = studentRepository.findAll();

        List<StudentResponse> responses = new ArrayList<>();

        for (Student student : students) {
            responses.add(convertToResponse(student));
        }

        return responses;
    }

    @Override
    public StudentResponse getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found with ID: " + id));

        return convertToResponse(student);
    }

    @Override
    public StudentResponse updateStudent(Long id, StudentRequest request) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found with ID: " + id));

        if (!student.getEmail().equals(request.getEmail())
                && studentRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists");
        }

        BeanUtils.copyProperties(request, student);

        Student updatedStudent = studentRepository.save(student);

        return convertToResponse(updatedStudent);
    }

    @Override
    public void deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found with ID: " + id));

        studentRepository.delete(student);
    }

    @Override
    public List<StudentResponse> searchByName(String name) {

        List<Student> students =
                studentRepository.findByStudentNameContainingIgnoreCase(name);

        List<StudentResponse> responses = new ArrayList<>();

        for (Student student : students) {
            responses.add(convertToResponse(student));
        }

        return responses;
    }

    @Override
    public List<StudentResponse> searchByEmail(String email) {

        List<Student> students =
                studentRepository.findByEmailContainingIgnoreCase(email);

        List<StudentResponse> responses = new ArrayList<>();

        for (Student student : students) {
            responses.add(convertToResponse(student));
        }

        return responses;
    }

    private StudentResponse convertToResponse(Student student) {

        StudentResponse response = new StudentResponse();

        BeanUtils.copyProperties(student, response);

        return response;
    }
}