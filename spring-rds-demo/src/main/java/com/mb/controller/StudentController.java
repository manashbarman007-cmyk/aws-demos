package com.mb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mb.entity.Student;
import com.mb.service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	private StudentService service;
	
	@PostMapping("/save")
	public ResponseEntity<Student> insert(@RequestBody Student student) {
		Student saveStudent = service.saveStudent(student);
		return ResponseEntity.ok(saveStudent);
	}
	
	@GetMapping("/email/{email}")
	public ResponseEntity<Student> getStudent(@PathVariable String email) {
		Student student = service.getStudentByEmail(email);
		return ResponseEntity.ok(student);
	}

}
