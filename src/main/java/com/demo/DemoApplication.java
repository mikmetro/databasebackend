package com.demo;

import com.demo.repository.ProductRepository;
import com.demo.entity.Supplier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(ProductRepository repository) {
		return (args) -> {
			repository.findAll().forEach(product -> {
				Supplier supplier = product.getSupplier();
				System.out.println(supplier.getName());
			});
		};
	}
}
