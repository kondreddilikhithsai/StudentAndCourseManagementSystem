package com.example.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByCourseNameContainingIgnoreCase(String courseName);

    List<Course> findByTechnologyIgnoreCase(String technology);

    List<Course> findByTechnologyContainingIgnoreCase(String technology);
}