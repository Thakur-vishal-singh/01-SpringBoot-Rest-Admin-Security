package tech.vishal.runner;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;
import tech.vishal.Application;
import tech.vishal.model.Employee;
import tech.vishal.util.ApplicationUtil;


@Component
public class MyAppRunner implements ApplicationRunner {


	@Autowired(required = false)
	RestTemplate restTemplate;

	
	final private RestClient restClient = RestClient.create();


	
	@Override
	public void run(ApplicationArguments args) throws Exception {

		try (Scanner sc = new Scanner(System.in)) {

//			System.out.println("enter the Employee id :::::");
//			Integer id = sc.nextInt();
//
//			System.out.println("getForObject() method use {inetanally code three parameter , url, class for field, id} ");
//
//			// it will accept only three filed 1) url, 2) employee.class, and we will not get the header and status code. third is the id
//			
//			Employee forObject = restTemplate.getForObject(ApplicationUtil.GET_EMP_BY_ID_URL, Employee.class, id + 1);
//
//			if (forObject != null) {
//				System.out.println("Succcess full get the data");
//				System.out.println(forObject);
//			}else {
//				System.out.println("some error occure for the get method "+id);
//			}
//			
//			
//			
//			System.out.println("=====".repeat(30));
//			Employee emp = new Employee();
//			emp.setEName("vishal singh");
//			emp.setEmail("vishalsingh@gmail.com");
//			emp.setSal(2000.0);
//			
//			// creating the header
//			HttpHeaders header = new HttpHeaders();
//			header.setContentType(MediaType.APPLICATION_JSON);
//
//			// creating the HttpEntity for the Body and Headers wrap 
//			HttpEntity<Employee> request  = new HttpEntity<Employee>(emp,header);
//			
//			// now Post it
//			Employee forObject2 = restTemplate.postForObject(
//							ApplicationUtil.POST_EMP_SEND_URL,
//							request,
//							Employee.class
//							);
//			
//			if (forObject2 != null) {
//				System.out.println("suucess fully post");
//			System.out.println(forObject2);
//			}else {
//				System.out.println("some error occure for post method "+emp);
//			}
//			
//			
//			
//			
//			System.out.println("=====".repeat(30));
//			System.out.println("enter the id for the delete ::::");
//			Integer deleteId = sc.nextInt(); 
//			 restTemplate.delete(ApplicationUtil.DELETE_EMP_URL,deleteId);

			 
			 
			 
	
			
			 System.out.println("\n\n"+"*".repeat(25)+"the getForObject ot PostFoObject Or Delete is over"+"*".repeat(25)+"\n\n");
			
			 
			 System.out.println("Enter the id number for get the data ::::");
			 Integer getId = sc.nextInt();
			
			System.out.println("=====".repeat(30));
			System.out.println("exchnage method interanlly it take {url ,HttpMethod type [get, post, delete etc] response for send if need, class field , id }");
//		   it will take the url, HttpMethod type like anyone {1 get 2 post, 3 delete}, response what to send if , class for field , data send id post save like that
			ResponseEntity<Employee> exchange = restTemplate.exchange(
											ApplicationUtil.GET_EMP_BY_ID_URL, 
											HttpMethod.GET,
											null,
											Employee.class, 
											getId);
			
			if (exchange != null) {
				System.out.println(exchange.getBody());
			}
			
			
			
			
			
			
//			System.out.println("=====".repeat(30));
//	     // this is for the save new employee
//			
//			Employee emp2 = new Employee();
//			emp2.setEName("vishal singh");
//			emp2.setEmail("vishal123@gmail.com");
//			emp2.setSal(2000.0);
//			
//			HttpHeaders http = new HttpHeaders();
//		//   http.add("Content-type", "applocation/xml");
//			http.setContentType(MediaType.APPLICATION_JSON);											
//	   //		http.add("Accept", "application/json");
//			http.setAccept(List.of(MediaType.APPLICATION_XML));
//			
//			
//			// make sure should use first data then headers 
//			HttpEntity<Employee>  httpEntity = new  HttpEntity<>(emp2,http);
//			
//			ResponseEntity<Employee> exchange2 = restTemplate.exchange(
//												ApplicationUtil.POST_EMP_SEND_URL,
//												HttpMethod.POST,
//												httpEntity,
//												Employee.class
//												);
//			
//			boolean is2xxSuccessful = exchange2.getStatusCode().is2xxSuccessful();
//			if(is2xxSuccessful) {
//				System.out.println("the body is send success"+exchange2.getBody());
//				System.out.println(""+exchange2.getStatusCode().value());
//				System.out.println(""+exchange2.getHeaders().values());
//			}else {
//				System.out.println("some error"+exchange2.getStatusCode().value());
//			}
			
			
			
			
			
			
			
			System.out.println("====".repeat(30));
//			this is for the new update employee 
			System.out.println("Enter the Employee id to patch :::");
			Integer updateId = sc.nextInt();
			sc.nextLine();
			
			HttpHeaders httpHeader = new HttpHeaders();
			httpHeader.setContentType(MediaType.APPLICATION_XML);
			httpHeader.setAccept(List.of(MediaType.APPLICATION_JSON));
			
			Map<String , Object> updateMap = new HashMap<>();
			
			System.out.println("enter the email for the upate ");
			String newName = sc.nextLine(); 
			updateMap.put("email", newName);
			
			System.out.println("enter the sal for the update");
			Double newSal = sc.nextDouble();
			updateMap.put("sal", newSal);
			
			HttpEntity<Map<String, Object>> httpEntity1 = new HttpEntity<Map<String,Object>>(updateMap,httpHeader);
			//RestTemplate don't support the patch mapping so we should used the RestClient here now
			ResponseEntity<Employee> exchange3 = restTemplate.exchange(
								ApplicationUtil.PATCH_BY_ID_URL,		// Partial Update EndPoint
								HttpMethod.PATCH,							// method type 
								httpEntity1,										// HttpEntity for set data and content type and accept type
								Employee.class,									// for employee fields 
								updateId);											// update id for update 
			
			if(exchange3.getStatusCode().is2xxSuccessful()) {
				System.out.println(exchange3.getStatusCode().value());
				System.err.println("the data ::::"+exchange3.getBody());
				System.out.println(exchange3.hashCode());
			}					//		||
//										|| this is the replacement for the patch not support in the restTemplate 
//										||
//			ResponseEntity<Employee> entity = restClient.patch()
//			.uri(ApplicationUtil.PATCH_BY_ID_URL,updateId)
//			.headers(headers ->{
//				headers.setContentType(MediaType.APPLICATION_XML);
//				headers.setAccept(List.of(MediaType.APPLICATION_JSON));
//			})
//			.body(updateMap)
//			.retrieve()
//			.toEntity(Employee.class);
//			
//			if(entity.getStatusCode().is2xxSuccessful()) {
//				System.out.println("status code   		::::"+entity.getStatusCode().value());
//				System.out.println("get Body   			::::"+entity.getBody());
//				System.out.println("get the Headers ::::"+entity.getHeaders().values());
//			}
			
			
			
			
			System.out.println("=====".repeat(30));
			System.out.println("enter the id for delete :::;");
			Integer deleteId2 = sc.nextInt();
//			when we don't have any response to send from here like header if they are by default is JSON data only so we no need to use it 
			ResponseEntity<Void> exchange4 = restTemplate.exchange(
										ApplicationUtil.DELETE_EMP_URL,		 // url
										HttpMethod.DELETE,							// method type
										null,													// no body default json data
										Void.class,											// class fields
										deleteId2);										// input  for the id delete 
			
			
		} catch (HttpClientErrorException | HttpServerErrorException e) {
			System.out.println(e.getMessage());
			System.out.println(e.getStatusCode().value());
			System.out.println(e.getResponseHeaders().values());
		}

	}
	
	

}
