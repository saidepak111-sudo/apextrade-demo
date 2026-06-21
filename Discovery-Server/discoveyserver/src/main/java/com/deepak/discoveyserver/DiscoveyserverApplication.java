package com.deepak.discoveyserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class DiscoveyserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(DiscoveyserverApplication.class, args);
	}

}
