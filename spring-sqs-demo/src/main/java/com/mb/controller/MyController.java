package com.mb.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mb.producer.MyProducer;

@RestController
public class MyController {
	
	@Autowired
	private MyProducer producer;
	
	@PostMapping("/{message}")
	public ResponseEntity<Void> sendToSNSQueue(@PathVariable String message) {
		
		producer.sendMessage("MyQueue", message);
		
		return ResponseEntity.noContent().build();
	}

}
