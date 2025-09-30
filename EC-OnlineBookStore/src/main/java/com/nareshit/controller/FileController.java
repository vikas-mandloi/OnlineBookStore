package com.nareshit.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nareshit.entity.FileEntity;
import com.nareshit.service.FileService;

import io.swagger.v3.oas.annotations.tags.Tag;


@RestController
@Tag(name="FileController", description="file storation")
public class FileController {
    
	@Autowired
	private FileService fileService;
	
	
	@PostMapping("/uploadfile")
	public ResponseEntity<String> uploadFile(@RequestParam MultipartFile filev)throws IOException{
		FileEntity fileEntity = new FileEntity();
		fileEntity.setFileName(filev.getOriginalFilename());
		fileEntity.setFileType(filev.getContentType());
		fileEntity.setData(filev.getBytes());
		
		fileService.insertFile(fileEntity);
		
		return ResponseEntity.ok("file stored successfully: " + fileEntity.getFileName());
		
	}
	
	@PostMapping("/uploadfiless")
	public ResponseEntity<List<ResponseEntity<String>>> uploadMultipleFile(@RequestParam("files") MultipartFile[] files)throws IOException{
		List<ResponseEntity<String>> list = new ArrayList<>();

	  try {		
		for(MultipartFile file:files) {
			list.add(uploadFile(file));
		}
	  }catch(Exception e) {
		  e.printStackTrace();
	  }
	  return ResponseEntity.ok(list);
	}
}
