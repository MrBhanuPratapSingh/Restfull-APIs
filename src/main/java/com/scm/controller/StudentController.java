package com.scm.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.scm.dto.AddStudentRequestDto;
import com.scm.dto.StudentDto;


import com.scm.services.StudentService;

import jakarta.validation.Valid;

//import lombok.RequiredArgsConstructor;


//@RequiredArgsConstructor
@RestController
@RequestMapping("/students")
public class StudentController {
	

	private final StudentService studentService;
	

    public StudentController(StudentService studentService) {
		super();
		this.studentService = studentService;
	}
	@GetMapping
    public ResponseEntity<List<StudentDto>> getStudent() {
            
		return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
        //return ResponseEntity.ok(studentService.getAllStudents());
       
    }
//    @GetMapping("/students/{id}/{name}")
//    public String getStudentById(@PathVariable Long id,@PathVariable String name) {
//		return "Student with ID: " + id+" and Name: "+name;
//	}
	 @GetMapping("/{id}")
	    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
			return ResponseEntity.ok(studentService.getStudentById(id));
		}
	 
	 @PostMapping
	    public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto) {
	        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
	    }
	 
	 @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
	        studentService.deleteStudentById(id);
	        return ResponseEntity.noContent().build();
	    }
	 
	 @PutMapping("/{id}")
	    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @RequestBody AddStudentRequestDto addStudentRequestDto) {
	        StudentDto updatedStudent = studentService.updateStudent(id, addStudentRequestDto);
	        return ResponseEntity.ok(updatedStudent);
	    }
	 
	 @PatchMapping("/{id}")
	    public ResponseEntity<StudentDto> partiallyUpdateStudent(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
	        StudentDto updatedStudent = studentService.partiallyUpdateStudent(id, updates);
	        return ResponseEntity.ok(updatedStudent);
	    }
}


