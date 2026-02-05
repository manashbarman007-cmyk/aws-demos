package com.mb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mb.entity.User;
import com.mb.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;
	
	@PostMapping("/save")
	public ResponseEntity<String> insert(@RequestBody User user) {
		
		userService.insertInTable(user);
		return ResponseEntity.ok("Success");
	}
	
	@GetMapping("/get/{userId}")
	public ResponseEntity<User> get(@PathVariable String userId) {

		return ResponseEntity.ofNullable(userService.getUserById(userId));
	}
	
	@DeleteMapping("/delete/{userId}")
	public ResponseEntity<User> delete(@PathVariable String userId) {
		
		return ResponseEntity.ofNullable(userService.deleteUserById(userId));
	}
	
	
}
