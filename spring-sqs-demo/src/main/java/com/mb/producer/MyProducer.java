package com.mb.producer;


import org.springframework.stereotype.Service;

import com.amazonaws.services.sqs.AmazonSQSAsync;

import io.awspring.cloud.messaging.core.QueueMessagingTemplate;

@Service
public class MyProducer {

	private final QueueMessagingTemplate template;

	public MyProducer(AmazonSQSAsync sqs) {
		this.template = new QueueMessagingTemplate(sqs);
	}

	public void sendMessage(
			String queueName,
			String message
			) {

		template.convertAndSend(queueName, message);
	}
}
