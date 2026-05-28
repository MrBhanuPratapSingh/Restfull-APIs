package com.scm.services;

import java.util.List;
import java.util.Map;

import com.scm.dto.AddStudentRequestDto;
import com.scm.dto.StudentDto;

public interface StudentService {
	List<StudentDto> getAllStudents();

	StudentDto getStudentById(Long id);

	StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

	void deleteStudentById(Long id);

	StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

	StudentDto partiallyUpdateStudent(Long id, Map<String, Object> updates);

	

	

}
