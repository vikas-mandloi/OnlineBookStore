package com.nareshit.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterDto {
    
	private String firstName;
	
	private String lastName;
	
	@NotBlank(message="email cannot be blank")
	@Schema(name="email", description="xxx@gmail.com")
	private String email;
	
	@NotBlank(message="password cannot be blank")
	@Schema(name="password", description="xxxxxxxx")
	private String password;
	
	private Long contactId;

}
