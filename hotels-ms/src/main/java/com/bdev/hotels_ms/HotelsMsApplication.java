package com.bdev.hotels_ms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class HotelsMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(HotelsMsApplication.class, args);
	}

}
