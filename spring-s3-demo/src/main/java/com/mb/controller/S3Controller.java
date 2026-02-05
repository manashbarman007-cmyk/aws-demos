package com.mb.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.mb.service.S3Service;

@RestController
@RequestMapping("/file")
public class S3Controller {
	
	@Autowired
	private S3Service s3Service;
	
	@PostMapping("/upload") // we will pass the "file" with the query
	public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) {
		try {
			s3Service.uploadFile(file);
			return ResponseEntity.ok("File uploaded successfully");
		} catch (IOException e) {
			e.printStackTrace();
			return ResponseEntity.internalServerError().body("Error");
		}
	}
	
	@GetMapping("/download/{filename}") 
	public ResponseEntity<byte[]> download(@PathVariable String filename) {
		
		byte[] downloadFile = s3Service.downloadFile(filename);
		
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"") // Response Header
				.body(downloadFile);
		
		}
	
}

