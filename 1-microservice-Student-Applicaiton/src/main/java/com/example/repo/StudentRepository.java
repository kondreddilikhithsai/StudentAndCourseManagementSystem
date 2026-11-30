package com.example.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    List<Student> findByStudentNameContainingIgnoreCase(String studentName);

    List<Student> findByEmailContainingIgnoreCase(String email);

    boolean existsByEmail(String email);
}