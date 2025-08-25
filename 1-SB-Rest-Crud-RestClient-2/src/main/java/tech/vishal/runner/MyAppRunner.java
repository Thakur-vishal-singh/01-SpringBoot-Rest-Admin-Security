package tech.vishal.runner;

import java.util.Scanner;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClient;

import tech.vishal.model.Employee;
import tech.vishal.util.ApplicationUtil;

@Component
public class MyAppRunner implements ApplicationRunner {

	private final RestClient restClient = RestClient.create();
	
	
	@Override
	public void run(ApplicationArguments args) throws Exception {

//		ResponseEntity<?> response;
		
		try(
				Scanner sc = new Scanner(System.in)){
				System.out.println("Enter the EMPLOYEE ID ::::");
				Integer input = sc.nextInt();
//		
//				String url = ApplicationUtil.GET_EMPLOYE_ID_URL;
//				
//				ResponseEntity<Employee> response = restClient.get()
//							.uri(url, input)
//							.retrieve()
//							.toEntity(Employee.class);
//				
//				HttpStatusCode statusCode = response.getStatusCode();
//						
//				if(statusCode.is2xxSuccessful()) {
//					System.out.println("The Employee Receviced From Server Using RestClinet ::::");
//					System.out.println(response.getBody());
//				}

				 String url = ApplicationUtil.GET_EMPLOYE_ID_URL;

		            try {
		                // Use RestClient to make the GET call
		                ResponseEntity<Employee> response = restClient.get()
		                        .uri(url, input) // URI with path variable
		                        .retrieve()
		                        .toEntity(Employee.class); // Map to Employee.class

		                HttpStatusCode statusCode = response.getStatusCode();

		                if (statusCode.is2xxSuccessful()) {
		                    System.out.println("✅ Employee received from server:");
		                    System.out.println(response.getBody());
		                }

		            } catch (HttpClientErrorException | HttpServerErrorException ex) {
		                // Handle 4xx and 5xx errors gracefully
		                System.out.println("❌ Error occurred while calling the API:");
		                System.out.println("Status Code: " + ex.getStatusCode());
		                System.out.println("Response Body: " + ex.getResponseBodyAsString());
		            }

		        } catch (Exception e) {
		            System.out.println("❗ Unexpected error: " + e.getMessage());
		        }
		    }
}
