package com.nareshit.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.nareshit.entity.UserRegister;
import com.nareshit.model.UserLogin;
import com.nareshit.model.UserRegisterDto;
import com.nareshit.model.UserRequest;

public interface UserRegisterService{
	
	public UserRegister insertUserRegister(UserRegisterDto userRegisterDto);
	public UserRequest getUserDetails(Long id);
	public UserRegister checkUserDetails(UserLogin userLogin);
	public String saveUserAndFile(UserRegisterDto userDto, MultipartFile[] files)throws IOException;
	public List<UserRegister> getAllUsers();

}