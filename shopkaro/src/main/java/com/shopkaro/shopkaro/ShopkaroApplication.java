package com.shopkaro.shopkaro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing

public class ShopkaroApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopkaroApplication.class, args);
	}

}
