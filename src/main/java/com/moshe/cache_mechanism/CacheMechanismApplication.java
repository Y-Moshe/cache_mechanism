package com.moshe.cache_mechanism;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class CacheMechanismApplication {

	public static void main(String[] args) {
		SpringApplication.run(CacheMechanismApplication.class, args);
	}

}
