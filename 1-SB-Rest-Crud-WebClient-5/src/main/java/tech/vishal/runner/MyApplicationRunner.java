package tech.vishal.runner;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import tech.vishal.model.Employee;
import tech.vishal.util.ApplicationUtils;

public class MyApplicationRunner implements ApplicationRunner {

	@Override
	public void run(ApplicationArguments args) throws Exception {
		// TODO Auto-generated method stub

		WebClient webClient = WebClient.create();
		
		// this is as pipe line which  is store in the mono it will used when we want to retrieve or send the single object data 
		Mono<Employee> employeeMono = webClient.get()
										.uri(ApplicationUtils.GET_EMP_BY_ID_URL,1)
										.retrieve()
										.bodyToMono(Employee.class);
		
		
//		when we write this it will called the mono which store the pipe  line and call that EndPoint URL 
		employeeMono.subscribe(employee -> System.out.println(employee));
//		after calling this it will not wait for full response it will go to the next line to execute other STMT
		
		
// it use when we want  to call the multiple values for the retrieve multiple values so it will start from 0 to end calls from the server 
		Flux<Employee> bodyToFlux = webClient.get()
																		.uri(ApplicationUtils.GET_EMP_ALL_URL)
																		.retrieve()
																		.bodyToFlux(Employee.class);
		
		
//		it will call the all values from the bodyToFlux from 0 to end of the values 
		bodyToFlux.subscribe(employee-> System.out.println(employee));
		
		
		
		Employee emp = new Employee();
		
		emp.setEName("visu");
		emp.setSal(200000.0);
		emp.setEmail("visu@gmail.com");
		
		Mono<Employee> bodyToMono = webClient.post()
																				.uri(ApplicationUtils.POST_EMP_SAVE)
																				.contentType(MediaType.APPLICATION_JSON)
																				.bodyValue(emp)
																				.retrieve()
																				.bodyToMono(Employee.class);
		
		
//		Roy Fielding he is invented the HTTP protocol 
		bodyToMono.subscribe(System.out::println);
		
		
	}
	
	
	 

}
