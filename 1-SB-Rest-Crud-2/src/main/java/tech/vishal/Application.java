package tech.vishal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;

// this we can keep in the any package but it should be a sub package 
@OpenAPIDefinition(
		info = @Info(
				title = "Employee Management Application",
				version = "1.0",
				description = "Comprehensive api for managing employee",
				contact = @Contact(name="API Support Team", email="Support@employement.com", url="http://employement.com/support"),
				license = @License(name="vishal tech", url="https://vishal.tech")
			),
		servers = {
				@Server(url = "http://localhost:8082",  description = "Development Server"),
				@Server(url = "https://api.employment.com", description = "Production Server")
		}
		
		)
@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
