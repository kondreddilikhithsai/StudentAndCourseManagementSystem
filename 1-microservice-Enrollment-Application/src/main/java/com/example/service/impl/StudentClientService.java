
package com.example.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.dto.StudentDto;
import com.example.openfiegn.StudentFeignClient;

import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class StudentClientService {

    @Autowired
    private StudentFeignClient studentFeignClient;

    @CircuitBreaker(
        name = "studentService",
        fallbackMethod = "studentFallback"
    )
    public StudentDto getStudentById(Long id) {

        System.out.println(">>> StudentClientService called");

        return studentFeignClient.getStudentById(id);
    }

    public StudentDto studentFallback(Long id, Throwable ex) {

        System.out.println(">>> Student Circuit Breaker Fallback Called");
        System.out.println(">>> Exception: " + ex.getMessage());

        if (ex instanceof FeignException.NotFound) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Student does not exist"
            );
        }

        throw new ResponseStatusException(
            HttpStatus.SERVICE_UNAVAILABLE,
            "Student Service is unavailable"
        );
    }
}
