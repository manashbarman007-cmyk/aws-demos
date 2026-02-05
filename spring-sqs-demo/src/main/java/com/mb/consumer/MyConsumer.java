package com.mb.consumer;

import org.springframework.stereotype.Service;

import io.awspring.cloud.messaging.listener.annotation.SqsListener;

@Service
public class MyConsumer {
	
	@SqsListener(value = "MyQueue")
	public void listener(String message) {
		System.out.println("Received message : " + message);
	}

}
