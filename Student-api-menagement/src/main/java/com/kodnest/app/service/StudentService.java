package com.kodnest.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kodnest.app.entity.StudentEntity;
import com.kodnest.app.repository.StudentRepo;

@Service
public class StudentService {
	StudentRepo studentRepo;

	public StudentService(StudentRepo studentRepo) {
		super();
		this.studentRepo = studentRepo;
	}
	
	
	public List<StudentEntity> getAllStudents(){
		return studentRepo.findAll();
	}
	
	public StudentEntity getStudentById(int id) {
		return studentRepo.findById(id).orElse(null);
	}
	
	public void deleteStudentById(StudentEntity ref) {
		
		studentRepo.delete(ref);
	}
	
	public StudentEntity addStudent(StudentEntity ref) {
		return studentRepo.save(ref);
	}
}