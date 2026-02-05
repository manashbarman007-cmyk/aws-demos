package com.mb.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mb.entity.User;
import com.mb.repo.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public void insertInTable(User User) {
		
		userRepository.save(User);
		
	}

	public User getUserById(String userId) {
		return userRepository.findById(userId);
	}
	
	public User deleteUserById(String userId) {
		return userRepository.deleteById(userId);
	}
}
