package com.scm.services.imp;

import java.util.List;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.scm.dto.AddStudentRequestDto;
import com.scm.dto.StudentDto;
import com.scm.entity.Student;
import com.scm.repository.StudentRepository;
import com.scm.services.StudentService;

//import lombok.RequiredArgsConstructor;



@Service
//@RequiredArgsConstructor

public class StudentServiceImp implements StudentService{
	
	private final StudentRepository studentRepository;
	private final ModelMapper modelMapper;
	
    
	 public StudentServiceImp(StudentRepository studentRepository,
             ModelMapper modelMapper) {

this.studentRepository = studentRepository;
this.modelMapper = modelMapper;
}

	@Override
	public List<StudentDto> getAllStudents(){
		List<Student> students=studentRepository.findAll();
		List<StudentDto> studentDtoList=students.stream()
				.map(student->new StudentDto(student.getId(),student.getName(),student.getEmail()))
				.toList();
		return studentDtoList;
	}


	


	@Override
	public StudentDto getStudentById(Long id) {
		// TODO Auto-generated method stub
		
		Student student=studentRepository.findById(id).orElseThrow(()->new RuntimeException("Student not found with id: "+id));
	    return modelMapper.map(student, StudentDto.class); 
}

	@Override
	public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
		// TODO Auto-generated method stub
		Student newStudent=modelMapper.map(addStudentRequestDto, Student.class);
		Student Student=studentRepository.save(newStudent);
		return modelMapper.map(Student, StudentDto.class);
	}

	@Override
	public void deleteStudentById(Long id) {
		// TODO Auto-generated method stub
		if(!studentRepository.existsById(id)) {
			throw new RuntimeException("Student not found with id: "+id);
		}
		studentRepository.deleteById(id);
	}

	@Override
	public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
		// TODO Auto-generated method stub
		Student existingStudent=studentRepository.findById(id).orElseThrow(()->new RuntimeException("Student not found with id: "+id));
		modelMapper.map(addStudentRequestDto, existingStudent);
		Student updatedStudent=studentRepository.save(existingStudent);
		return modelMapper.map(updatedStudent, StudentDto.class);
		
	}

	@Override
	public StudentDto partiallyUpdateStudent(Long id, Map<String, Object> updates) {
		Student existingStudent=studentRepository.findById(id).orElseThrow(()->new RuntimeException("Student not found with id: "+id));
         updates.forEach((key,value)->{
			 switch(key) {
			 case "name":
				 existingStudent.setName((String)value);
				 break;
			 case "email":
				 existingStudent.setEmail((String)value);
				 break;
			 default:
				 throw new RuntimeException("Invalid field: "+key);
			 }
		 });
         		Student updatedStudent=studentRepository.save(existingStudent);
         				return modelMapper.map(updatedStudent, StudentDto.class);
	}
}
 