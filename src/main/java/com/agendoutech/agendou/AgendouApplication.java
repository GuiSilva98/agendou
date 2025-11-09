package com.agendoutech.agendou;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AgendouApplication {

	public static void main(String[] args) {
		SpringApplication.run(AgendouApplication.class, args);
	}

}
