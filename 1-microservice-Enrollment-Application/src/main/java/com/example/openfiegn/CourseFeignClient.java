package com.example.openfiegn;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.dto.CourseDto;
import com.example.dto.CourseFallback;

@FeignClient(name = "course-feign-client",fallback=CourseFallback.class, path = "/api/courses")
public interface CourseFeignClient {

	@GetMapping("/{id}")
	CourseDto getCourseById(@PathVariable("id") Long id);
}