package com.nareshit.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserLogin {
	
	@NotBlank
	@Schema(name="email", description="abc@gmail.com")
    private String email;
	
	@NotBlank
	@Schema(name="password", description="xxxxxx")
    private String password;
}
