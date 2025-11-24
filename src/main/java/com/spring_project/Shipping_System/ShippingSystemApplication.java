package com.spring_project.Shipping_System;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.spring_project.Shipping_System.repository")
public class ShippingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShippingSystemApplication.class, args);
	}

}
