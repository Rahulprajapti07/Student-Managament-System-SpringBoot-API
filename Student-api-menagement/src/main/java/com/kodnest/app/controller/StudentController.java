package com.kodnest.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodnest.app.entity.StudentEntity;
import com.kodnest.app.service.StudentService;

@RestController
@RequestMapping("/stuapi")
public class StudentController {
	StudentService service;

	public StudentController(StudentService service) {
		super();
		this.service = service;
	}
	
	@GetMapping("/students")
	public List<StudentEntity> getAllStudent(){
		return service.getAllStudents();
	}
	
	@GetMapping("/student/{id}")
	public StudentEntity getStudentById(@PathVariable int id) {
		return service.getStudentById(id);
	}
	
	@PostMapping("/addstudent")
	public String addStudent(@RequestBody StudentEntity ref) {
		service.addStudent(ref);
		return "Student added";
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteStudent(@PathVariable int id) {
		StudentEntity ref =  service.getStudentById(id);
		if(ref!=null) {
			service.deleteStudentById(ref);
			return "Student deleted";
		} else {
			return "Student not found";
		}
	}
	
	@PutMapping("/student")
	public StudentEntity updateStudent(@RequestBody StudentEntity ref) {
		StudentEntity existiing = service.getStudentById(ref.getId());
		if(existiing != null) {
			existiing.setName(ref.getName());
			existiing.setAge(ref.getAge());
			existiing.setMarks(ref.getMarks());
			existiing.setEmail(ref.getEmail());
			return service.addStudent(ref);
		} else {
			return null;
		}
	}
}
