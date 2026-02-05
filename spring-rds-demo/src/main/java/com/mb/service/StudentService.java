package com.mb.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mb.entity.Student;
import com.mb.repository.StudentRepo;

@Service
public class StudentService{

	@Autowired
	private StudentRepo repo;
	
	public Student saveStudent(Student student) {
		return repo.save(student);
	}

	public Student getStudentByEmail(String email) {
	    return	repo.findByEmail(email)
	    		.orElseThrow(() -> new RuntimeException("No such student"));
	}
}
