package com.deepak.stockPriceManipulator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
@EnableScheduling
@SpringBootApplication
public class stockPriceManipulatorApplication {

	public static void main(String[] args) {
		SpringApplication.run(stockPriceManipulatorApplication.class, args);
	}

}
