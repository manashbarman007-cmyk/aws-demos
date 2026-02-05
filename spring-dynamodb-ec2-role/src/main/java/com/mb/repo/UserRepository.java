package com.mb.repo;

import org.springframework.stereotype.Repository;

import com.mb.entity.User;

import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

@Repository
public class UserRepository {

	private final DynamoDbTable<User> userDbTable;
	
	// constructor
	public UserRepository(DynamoDbEnhancedClient enhancedClient) {
		this.userDbTable = enhancedClient.table("users", TableSchema.fromBean(User.class));
	}
	
	public void save (User user) {
		userDbTable.putItem(user);
	}
	
	public User findById (String userId) {
		return userDbTable.getItem(Key.builder().partitionValue(userId).build());
	}
	
	public User deleteById (String userId) {
		User deleteItem = userDbTable.deleteItem(Key.builder().partitionValue(userId).build());
		return deleteItem;
	}
}
