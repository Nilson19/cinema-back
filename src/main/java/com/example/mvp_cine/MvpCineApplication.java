package com.example.mvp_cine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class MvpCineApplication {
	public static void main(String[] args) {
		SpringApplication.run(MvpCineApplication.class, args);
	}
}
