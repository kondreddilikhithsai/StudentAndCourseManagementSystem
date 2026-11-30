
package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;

@RestController
@RequestMapping("/api/circuit")
public class CircuitBreakerController {

    @Autowired
    private CircuitBreakerRegistry circuitBreakerRegistry;

    @GetMapping("/student/status")
    public String getStudentStatus() {
        return circuitBreakerRegistry
                .circuitBreaker("studentService")
                .getState().toString();
    }

    @GetMapping("/course/status")
    public String getCourseStatus() {
        return circuitBreakerRegistry
                .circuitBreaker("courseService")
                .getState().toString();
    }

    // NEW METHOD
    @GetMapping("/student/metrics")
    public String getStudentMetrics() {

        var circuitBreaker = circuitBreakerRegistry
                .circuitBreaker("studentService");

        var metrics = circuitBreaker.getMetrics();

        return "State: " + circuitBreaker.getState()
                + ", Failed Calls: " + metrics.getNumberOfFailedCalls()
                + ", Buffered Calls: " + metrics.getNumberOfBufferedCalls()
                + ", Failure Rate: " + metrics.getFailureRate();
    }
}
