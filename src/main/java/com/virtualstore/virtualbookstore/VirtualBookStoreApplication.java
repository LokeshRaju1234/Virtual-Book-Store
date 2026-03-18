package com.virtualstore.virtualbookstore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity //provides methods for restricting code logic like for admin control
public class VirtualBookStoreApplication {

	public static void main(String[] args)
	{
		SpringApplication.run(VirtualBookStoreApplication.class, args);
	}

}
