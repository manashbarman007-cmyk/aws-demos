package com.mb.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.sqs.AmazonSQSAsync;
import com.amazonaws.services.sqs.AmazonSQSAsyncClientBuilder;

@Configuration
public class SnsClientConfig {
	
	@Bean
	public AmazonSQSAsync config(
			@Value("${cloud.aws.credentials.access-key}") String accessKey,
			@Value("${cloud.aws.credentials.secret-key}") String secretKey,
			@Value("${cloud.aws.region.static}") String region
			) {
		
		BasicAWSCredentials basicAWSCredentials = new BasicAWSCredentials(accessKey, secretKey);	
		return AmazonSQSAsyncClientBuilder
	        	.standard()
	        	.withRegion(region)
	        	.withCredentials(new AWSStaticCredentialsProvider(basicAWSCredentials))
	        	.build();
		
	}

}
