package com.example.openfiegn;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.dto.StudentDto;
import com.example.dto.StudentFallback;

@FeignClient(name = "student-feign-client",fallback=StudentFallback.class,path="/api/students")
public interface StudentFeignClient {

	@GetMapping("/students/{id}")
	StudentDto getStudentById(@PathVariable("id") Long id);
}