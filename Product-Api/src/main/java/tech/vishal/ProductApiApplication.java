package tech.vishal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import tech.vishal.entity.ProductCategory;
import tech.vishal.repository.ProductCategoryRepository;

@SpringBootApplication
public class ProductApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductApiApplication.class, args);
	}
	
	
	@Bean
	public CommandLineRunner seedCategories(ProductCategoryRepository repo) {
	    return args -> {
	        if (repo.count() == 0) {
	            repo.save(new ProductCategory(null, "Electronics"));
	            repo.save(new ProductCategory(null, "Books"));
	        }
	    };
	}
}
