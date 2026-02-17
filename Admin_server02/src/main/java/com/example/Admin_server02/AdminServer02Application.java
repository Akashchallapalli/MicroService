package com.example.Admin_server02;

import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAdminServer
public class AdminServer02Application {

	public static void main(String[] args) {
		SpringApplication.run(AdminServer02Application.class, args);
	}

}
