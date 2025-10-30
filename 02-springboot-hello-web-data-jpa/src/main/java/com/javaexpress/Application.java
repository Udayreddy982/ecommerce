package com.javaexpress;

import com.javaexpress.model.Product;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@ComponentScan
@EnableAutoConfiguration
@SpringBootConfiguration // @Configuration only
//@ComponentScan(basePackages = {"com.javaexpress","org.test"})
public class Application {

    private final Product product;

    Application(Product product) {
        this.product = product;
    }

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	// @Configuration @Bean
	
	@Bean
	public RestTemplate getRestTemplate() {
		System.out.println("RestTemplate Object created by IOC");
		return new RestTemplate();
	}
}
