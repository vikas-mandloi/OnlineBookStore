package com.nareshit.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nareshit.entity.UserRegister;
import com.nareshit.model.ResponseMessage;
import com.nareshit.model.UserLogin;
import com.nareshit.model.UserRegisterDto;
import com.nareshit.model.UserRequest;
import com.nareshit.service.UserRegisterService;
import com.nareshit.utility.Constants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="UserRegisterController", description="User Register and Login")
@RestController
public class UserRegisterController{
	
	private static final Logger logger = LoggerFactory.getLogger(UserRegisterController.class);
	
	@Autowired
	private UserRegisterService userRegisterService;
	
	@Operation(method="creat user register", description="e commerece online books store  register the users")
	@ApiResponses({
			@ApiResponse(responseCode="201", description="user created successfull"),
			@ApiResponse(responseCode="400", description="user register failure"),
			@ApiResponse(responseCode="500", description="internal server error")
			})
	@PostMapping("/userregisters")
	public ResponseEntity<ResponseMessage> createUserRegister(@RequestBody UserRegisterDto userRegisterDto){
	  logger.info("user registration api started");
	  try {
		  
		if(userRegisterDto.getEmail()==null || userRegisterDto.getEmail().isBlank()
				|| userRegisterDto.getPassword()==null || userRegisterDto.getPassword().isBlank()) {
			
			logger.debug("Recieved UserRegister data: " + userRegisterDto);
			logger.warn("missing email and password registration details");
			logger.error("User Registration email or password mission: Bad Request data");
			return ResponseEntity
					.status(HttpStatus.BAD_REQUEST)
					.body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "email or password is empty"));
		}
		UserRegister userRegister = userRegisterService.insertUserRegister(userRegisterDto);
		
		if(userRegister != null) {
			return ResponseEntity
					.status(HttpStatus.CREATED)
					.body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "user registration successfully", userRegister));
		}else {
			return ResponseEntity
					.status(HttpStatus.BAD_REQUEST)
					.body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "user registration failed"));
		}
		
	 }catch(Exception e) {
		return ResponseEntity
				.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "internal server error"));
	 }
	} 
	
	
	@Operation(method="get user details", description="e commerece online books store  register the users")
	@ApiResponses({
		@ApiResponse(responseCode="202", description="user found successfully"),
		@ApiResponse(responseCode="400", description="user not found"),
		@ApiResponse(responseCode="500", description="internal server error")
	})
	@GetMapping("/userdetails/{id}")
    public ResponseEntity<ResponseMessage> getUserName(@PathVariable Long id) {
	   try {	
		   UserRequest userRequest = userRegisterService.getUserDetails(id);
		   
		   if(userRequest != null) {
			   return ResponseEntity
					   .status(HttpStatus.ACCEPTED)
					   .body(new ResponseMessage(HttpURLConnection.HTTP_ACCEPTED, Constants.SUCCESS, "user found", userRequest));
		   }else {
			   return ResponseEntity
					   .status(HttpStatus.BAD_REQUEST)
					   .body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "user not found"));
		   }
		   
		   
	   }catch(Exception e) {
		   return ResponseEntity
				   .status(HttpStatus.INTERNAL_SERVER_ERROR)
				   .body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "internal server error"));
	   }
	}
	
	@Operation(method="user login", description="e commerece online books store  register the users")
	@ApiResponses({
		@ApiResponse(responseCode="200", description="user login successfully"),
		@ApiResponse(responseCode="400", description="invalid details"),
		@ApiResponse(responseCode="500", description="internal server error")
		
	})
	@PostMapping("/userlogin")
	public ResponseEntity<ResponseMessage> login(@RequestBody UserLogin userLogin){
		try {
		if(userLogin.getEmail()==null || userLogin.getEmail().isBlank()
				|| userLogin.getPassword()==null ||  userLogin.getPassword().isBlank()) {
			return ResponseEntity.ok(
					new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "email or password is blank"));
		}
		
		UserRegister user = userRegisterService.checkUserDetails(userLogin);
		if(user != null) {
			return ResponseEntity.ok(
					new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "user login successfully", user));
		}else {
			return ResponseEntity.ok(
					new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "wrong email or password"));
		}
		
		}catch(Exception e) {
			return ResponseEntity.ok(
					new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "internal server error"));
		}
	}
    
	@PostMapping("/userfileuploads")
	public ResponseEntity<ResponseMessage> insertUserAndFile(@RequestParam String userJson, @RequestParam MultipartFile[] files){
		try {
			UserRegisterDto userDto = new ObjectMapper().readValue(userJson, UserRegisterDto.class);
			if(userDto.getEmail()==null||userDto.getEmail().isBlank()||
					userDto.getPassword()==null||userDto.getPassword().isBlank()||files.length==0){
				
				return ResponseEntity
						.status(HttpStatus.BAD_REQUEST)
						.body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "user data or file is not given"));
			}
			
			String msg = userRegisterService.saveUserAndFile(userDto, files);
	
			return ResponseEntity
						.status(HttpStatus.CREATED)
						.body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "user data and file stored successfully"));
			
			
		}catch(Exception e) {
			return ResponseEntity
					.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "internal server error"));
		}
	}
	
	@Operation(method="allUsers", description="e commerece online books store  register the users")
	@ApiResponses({
			@ApiResponse(responseCode="200", description="all users retrived successfully"),
			@ApiResponse(responseCode="500", description="internal server error")
	})
	@GetMapping("/allusers")
	public ResponseEntity<ResponseMessage> allUsers(){
		try {
			List<UserRegister> list = userRegisterService.getAllUsers();
			
			return ResponseEntity
					.status(HttpStatus.ACCEPTED)
					.body(new ResponseMessage(HttpURLConnection.HTTP_ACCEPTED, Constants.SUCCESS, "user found successfully", list));
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					   .body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,"internal server error"));
		}
	}
	
}