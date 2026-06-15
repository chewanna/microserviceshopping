package com.sedena.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MicroserviceShoppingApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceShoppingApplication.class, args);
	}

}
