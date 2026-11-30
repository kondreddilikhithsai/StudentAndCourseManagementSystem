package com.example.dto;

import org.springframework.stereotype.Component;

import com.example.openfiegn.StudentFeignClient;
@Component
public class StudentFallback implements StudentFeignClient {

	@Override
	public StudentDto getStudentById(Long id) {
		
		StudentDto student = new StudentDto();
		student.setStudentId(id);
		student.setStudentName("Student service unavailable");
		student.setEmail("Not Available ");
		student.setMobileNumber("Not Available ");
		student.setAddress("Not Available");
		student.setQualification("Not Available");
		return student;
	}

}
