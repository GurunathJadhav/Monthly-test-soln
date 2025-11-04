package com.aseuro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class CsvFileUploadApplication {

	public static void main(String[] args) {
		SpringApplication.run(CsvFileUploadApplication.class, args);
	}

}
