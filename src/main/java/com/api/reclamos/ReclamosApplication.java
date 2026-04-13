package com.api.reclamos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class ReclamosApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReclamosApplication.class, args);
	}

}
