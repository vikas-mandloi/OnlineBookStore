package com.nareshit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
		info = @Info(
				title="Ecommerce Book Store Management",
				version="1.0",
				description="Welcome to the Naresh i Technology",
				contact = @Contact(name="Naresh I Technology",
				                   email="vikas@gmail.com")))
@SpringBootApplication
@EnableCaching
public class EcOnlineBookStoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcOnlineBookStoreApplication.class, args);	    
    }

}
