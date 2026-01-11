package com.afsalcart.afsalcart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class AfsalcartApplication {

	public static void main(String[] args) {
		SpringApplication.run(AfsalcartApplication.class, args);
	}

}
