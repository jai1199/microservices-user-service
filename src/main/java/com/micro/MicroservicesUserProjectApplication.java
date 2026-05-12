package com.micro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MicroservicesUserProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroservicesUserProjectApplication.class, args);
	}

}
