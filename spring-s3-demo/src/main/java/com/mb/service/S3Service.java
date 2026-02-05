package com.mb.service;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
public class S3Service {
	
	@Autowired
	private S3Client s3Client;
	
	@Value("${aws.s3.bucket-name}")
	private String bucketName;
	
	public void uploadFile(MultipartFile file) throws IOException{
		s3Client.putObject(PutObjectRequest.builder() // This is the metadata of the object
				.bucket(bucketName)
				.key(file.getOriginalFilename()) // we will use the file name as the key
				.build(), 
				RequestBody.fromBytes(file.getBytes()) // The actual object to be uploaded
				);
		
	}
	
	public byte[] downloadFile(String key) { // we will provide the file name as the key
		ResponseBytes<GetObjectResponse> objectAsBytes = s3Client.getObjectAsBytes(
				(obj) -> obj.bucket(bucketName)
				         .key(key)
				         .build()
				         );
		
		return objectAsBytes.asByteArray();
	}

}
