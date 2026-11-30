package com.example.dto;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.example.openfiegn.CourseFeignClient;
@Component
public class CourseFallback implements CourseFeignClient {

	CourseDto course = new CourseDto();
	
	@Override
	public CourseDto getCourseById(Long id) {
		course.setCourseId(id);
		course.setCourseName("Course Service Unavailble");
		course.setCourseDescription("Please try again later");
		course.setCourseFee(BigDecimal.ZERO);
		course.setDuration(0);
		course.setTechnology("Not Avaiable ");
        course.setActive(false);		
		return course;
	}

}
