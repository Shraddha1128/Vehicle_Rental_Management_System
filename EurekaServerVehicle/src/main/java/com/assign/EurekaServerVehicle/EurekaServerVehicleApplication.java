package com.assign.EurekaServerVehicle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerVehicleApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServerVehicleApplication.class, args);
		System.out.println("Welcome to Vehicles Eureka Server");
	}

}
