package com.scaler.EcomProductService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.scaler.EcomProductService")
@EntityScan(basePackages = {"com.scaler.EcomProductService.model"})
@EnableJpaRepositories(basePackages = "com.scaler.EcomProductService.repository")
public class EcomProductServiceApplication {
//	@Autowired
//	private InitService initService;

	public static void main(String[] args) {

		SpringApplication.run(EcomProductServiceApplication.class, args);
	}


//	@Override
//	public void run(String... args) throws Exception {
//		initService.initialise();
//	}
}
