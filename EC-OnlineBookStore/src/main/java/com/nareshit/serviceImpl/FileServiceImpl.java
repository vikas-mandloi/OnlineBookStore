package com.nareshit.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nareshit.entity.FileEntity;
import com.nareshit.repository.FileRepo;
import com.nareshit.service.FileService;

@Service
public class FileServiceImpl implements FileService{

	@Autowired
	private FileRepo fileRepo;
	
	@Override
	public String insertFile(FileEntity file) {
		fileRepo.save(file);
		return "file stored";
	}
}
