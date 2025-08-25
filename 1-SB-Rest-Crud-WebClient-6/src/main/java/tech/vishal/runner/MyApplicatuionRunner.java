package tech.vishal.runner;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;
import tech.vishal.model.Employee;
import tech.vishal.util.ApplicationUtil;

@Component
public class MyApplicatuionRunner implements ApplicationRunner {

	@Override
	public void run(ApplicationArguments args) throws Exception {
		// TODO Auto-generated method stub
		
		WebClient webClient = WebClient.create();
		
//		it will print one data beacuse it mono can take 1 response object and we pass 1
		System.out.println("it will print one data beacuse it mono can take 1 response object and we pass 1 ");
		webClient.get()
						.uri(ApplicationUtil.GET_EMP_BY_ID_URL,1)
						.accept(MediaType.APPLICATION_JSON)
						.retrieve()
						.bodyToMono(Employee.class)
						.subscribe(System.out::print);
		
//		it will print one data beacuse it mono can take 1 response object and we pass 2 
		Mono<Employee> bodyToMono = webClient.get()
						.uri(ApplicationUtil.GET_EMP_BY_ID_URL,2)
						.accept(MediaType.APPLICATION_JSON)
						.retrieve()
						.bodyToMono(Employee.class);
		System.out.println("it will print one data beacuse it mono can take 1 response object and we pass 2 ");
		bodyToMono.subscribe(s -> System.out.println(s));
		
		Employee employee = Employee.builder()
														 .eName("pranay")
														 .email("pranay@gmail.com")
														 .sal(2000.0)
														 .build();
		
		Mono<Employee> bodyToMono2 = webClient.post()
					   .uri(ApplicationUtil.POST_EMP_SAVE)
					   .contentType(MediaType.APPLICATION_JSON)
					   .accept(MediaType.APPLICATION_XML)
					   .bodyValue(employee)
					   .retrieve()
					   .bodyToMono(Employee.class);
		
		bodyToMono2.subscribe(System.out::println);
//							||
//							||	 //same  this method also do but with the handle the data also 	
//     						||   	
//		Mono<Employee> bodyToMono3 = webClient.post()
//			    .uri(ApplicationUtil.POST_EMP_SAVE)
//			    .contentType(MediaType.APPLICATION_JSON)
//			    .accept(MediaType.APPLICATION_XML)
//			    .bodyValue(employee)
//			    .retrieve()
//			    .onStatus(status -> status.is4xxClientError(), response -> 
//			        response.bodyToMono(String.class)
//			                .map(body -> new RuntimeException("Client error: " + body))
//			    )
//			    .onStatus(status-> status.is5xxServerError(), response -> 
//			        response.bodyToMono(String.class)
//			                .map(body -> new RuntimeException("Server error: " + body))
//			    )
//			    .bodyToMono(Employee.class);
//
//			// ✅ Subscribe with Success & Error Handlers
//			bodyToMono2.subscribe(
//			    emp -> System.out.println("Employee Saved: " + emp),       // onNext
//			    error -> System.err.println("Error occurred: " + error)    // onError
//			);

		
		
		
		
		
//		flux can take multiple response from the client list of data employee etc 
		System.out.println("flux can take multile response from the client list of data employee etc ");
		webClient.get()
						.uri(ApplicationUtil.GET_EMP_ALL_URL)
						.accept(MediaType.APPLICATION_JSON)
						.retrieve()
						.bodyToFlux(Employee.class)
						.subscribe(System.out::println);
		
		
		
		
		
		
		// handling the error if come 
		Mono<Employee> bodyToMono4 =	webClient.get()
		.uri(ApplicationUtil.GET_EMP_BY_ID_URL,3)
		.accept(MediaType.APPLICATION_JSON)
		.retrieve()
		.onStatus(status -> status.is4xxClientError(), response ->
				response.bodyToMono(String.class)
								.map(body -> new RuntimeException("client error"+body))
				)
		.onStatus(status -> status.is5xxServerError(), response ->
		response.bodyToMono(String.class)
								.map(body -> new RuntimeException("Server Error ::::"+body))
				)
		.bodyToMono(Employee.class);

		bodyToMono4.subscribe(
			    emp -> System.out.println("Employee Saved: " + emp),       // onNext
			    error -> System.err.println("Error occurred: " + error)    // onError
			);
		
		
		
		
		
	}
}
