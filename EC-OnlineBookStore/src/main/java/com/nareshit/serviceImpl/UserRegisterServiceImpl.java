package com.nareshit.serviceImpl;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nareshit.entity.FileEntity;
import com.nareshit.entity.UserRegister;
import com.nareshit.model.UserLogin;
import com.nareshit.model.UserRegisterDto;
import com.nareshit.model.UserRequest;
import com.nareshit.repository.FileRepo;
import com.nareshit.repository.UserRegisterRepo;
import com.nareshit.service.UserRegisterService;


@Service
public class UserRegisterServiceImpl implements UserRegisterService{
	
	@Autowired
	private UserRegisterRepo userRegisterRepo;
	
	@Autowired
	private FileRepo fileRepo;
	
	@Override
	@CacheEvict(value="allUsers", allEntries=true)
	public UserRegister insertUserRegister(UserRegisterDto userRegisterDto) {
		UserRegister user = new UserRegister();
		try {
		   user.setFirstName(userRegisterDto.getFirstName());
		   user.setLastName(userRegisterDto.getLastName());
		   user.setEmail(userRegisterDto.getEmail());
		   user.setPassword(Base64.getEncoder().encodeToString(userRegisterDto.getPassword().getBytes()));
		   user.setContactId(userRegisterDto.getContactId());
		   userRegisterRepo.save(user);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return user;
	}

	@Override
	public UserRequest getUserDetails(Long id) {		
		Optional<UserRegister> userDetails = userRegisterRepo.findById(id);
		if(userDetails.isEmpty())
			return null;
		
		UserRegister user = userDetails.get();
		
		return new UserRequest(user.getFirstName(), user.getLastName());
	}
	
	@Override
	public UserRegister checkUserDetails(UserLogin userLogin) {
		try {
			UserRegister user = userRegisterRepo.findByEmail(userLogin.getEmail());
			if(user == null)
				return null;
			
			String pwd = user.getPassword();
			String decodePwd = new String(Base64.getDecoder().decode(pwd));
			System.out.println("user pwd= " + userLogin.getPassword());
			System.out.println("db pwd= " + decodePwd);
			if(decodePwd.equals(userLogin.getPassword())) 
				return user;
			
		}catch(Exception e) {
			e.getLocalizedMessage();
		}
		return null;
	}

	@Override
	public String saveUserAndFile(UserRegisterDto userDto, MultipartFile[] filesData) throws IOException {
		UserRegister user = new UserRegister();
		user.setFirstName(userDto.getFirstName());
		user.setLastName(userDto.getLastName());
		user.setEmail(userDto.getEmail());
		user.setPassword(userDto.getPassword());
		user.setContactId(userDto.getContactId());
		
		userRegisterRepo.save(user);
		
		for(MultipartFile fileData:filesData) {
			FileEntity file = new FileEntity();
			file.setFileName(fileData.getOriginalFilename());
			file.setFileType(fileData.getContentType());
			file.setData(fileData.getBytes());
			fileRepo.save(file);
		}
		
		return "success";
	}
	
	@Override
	@Cacheable("allUsers")
	public List<UserRegister> getAllUsers(){
		List<UserRegister> list = userRegisterRepo.findAll();
		System.err.println("hited on DB");
		return list;
	}
}