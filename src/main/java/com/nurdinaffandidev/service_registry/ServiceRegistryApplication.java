package com.nurdinaffandidev.service_registry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Main application class to start the Eureka Service Registry.
 * This application acts as a service registry where microservices
 * can register themselves and discover other registered services.
 */
@SpringBootApplication
@EnableEurekaServer // Enables Eureka Server functionality in this application
public class ServiceRegistryApplication {

	/**
	 * Main method to launch the Spring Boot application.
	 * @param args command-line arguments passed during application startup.
	 */
	public static void main(String[] args) {
		SpringApplication.run(ServiceRegistryApplication.class, args);
	}
}
