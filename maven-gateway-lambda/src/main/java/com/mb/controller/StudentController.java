package com.mb.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mb.entity.Student;

@RestController
@RequestMapping("/std")
public class StudentController {

	private List<Student> list;
	
	public StudentController() {
		this.list = new ArrayList<>();
	}
	
	@PostMapping("/save")
	public ResponseEntity<Student> save(@RequestBody Student student) {
		
		int id = student.getId();
		
		list.add(student);
		
		Student saved = list.stream().filter(std -> std.getId() == id).toList().get(0);
		
		return ResponseEntity.ok(saved);		
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Student> getById(@PathVariable int id) {
		
		Student saved = list.stream().filter(std -> std.getId() == id).toList().get(0);
		
		return ResponseEntity.ok(saved);		

	}
	
	
	@GetMapping("/getall")
	public ResponseEntity<List<Student>> getAll() {
		
		return ResponseEntity.ok(list);		
		
	}
}
