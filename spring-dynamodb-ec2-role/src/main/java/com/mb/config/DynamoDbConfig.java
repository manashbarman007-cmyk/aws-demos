package com.mb.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

@Configuration
public class DynamoDbConfig {
	
	// Step 1: Configure the DynamoDbClient Bean
	@Bean
	public DynamoDbClient config(
			@Value("${aws.region}") String region
			) {
	
		return DynamoDbClient.builder()
				.credentialsProvider(DefaultCredentialsProvider.create())
				.region(Region.of(region))
				.build();
			 
	}
	
	// Step 2: Configure the DynamoDbEnhancedClient Bean
	@Bean
	public DynamoDbEnhancedClient configEnhanced(DynamoDbClient dynamoDbClient) {
		return DynamoDbEnhancedClient.builder()
				.dynamoDbClient(dynamoDbClient)
				.build();
	}

}
