package tech.vishal.runner;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import tech.vishal.model.Employee;
import tech.vishal.util.ApplicationUtils;

@Component
public class MyAppRunner implements ApplicationRunner {

	@Autowired(required = false) // required false means if we have this in the spring container then add it if this not then don't add it and don't throw error 
	RestTemplate restTemplate;
	// here we not need to add the dependency more like  we add into the spring core the spring boot do the configuration 
	
	@Override
	public void run(ApplicationArguments args){

		try(
		Scanner sc = new Scanner(System.in)){
		System.out.println("Enter the EMPLOYEE ID using GetForObject ::::");
		Integer input = sc.nextInt();
		
//			public <T> T getForObject(String url, Class<T> responseType, Object... uriVariables)  we are using this override method here 
		Employee emp = restTemplate.getForObject(ApplicationUtils.GET_EMP_ID_URL, Employee.class, input);
//                                            this is the email URL link , email  class fields, value for the variable and this var-args multiple value can have but we are sending one value 
		
		System.out.println("The employee Received from server we use here GetForObject method  ::::");
		System.out.println(emp);
		
		
		
		
		System.out.println("====".repeat(30));
		System.out.println("Enter the EMPLOYEE ID using GetForEntity ::::");
		Integer input2 = sc.nextInt();
		ResponseEntity<Employee> forEntity = restTemplate.getForEntity(
								ApplicationUtils.GET_EMP_ID_URL, 
								Employee.class, 
								input2
								);

//		HttpHeaders headers = forEntity.getHeaders(); // it will return the header format 

		HttpStatusCode statusCode = forEntity.getStatusCode(); // it will get the code 
//		here if we get the status code if that status code is right then only we will print it or else we will not get the data let see 
		if(statusCode.is2xxSuccessful()) { 
			System.out.println("The employee Received from server we use here GetForEntity  method ::::");
			Employee body = forEntity.getBody();   // it will return the body means data
			System.out.println(body);
		}
		
		
		
		
		
		/*
		 * @param1 : request URL
		 *@param2 : HTTP Request method
		 *@param3 : request entity(used to send an object in the request body if we not sending then null )
		 *@Param4 : response type
		 *@Param5 : values to set in URL variable 
		 *
		 */
		System.out.println("====".repeat(30));
		System.out.println("Enter the EMPLOYEE ID using Exchange method ::::");
		Integer input3 = sc.nextInt();
		ResponseEntity<Employee> exchange = restTemplate.exchange(ApplicationUtils.GET_EMP_ID_URL, HttpMethod.GET,null,Employee.class,input3);
		HttpStatusCode statusCode2 = exchange.getStatusCode();
		if(statusCode2.is2xxSuccessful()) {
			System.out.println("The employee Received from server we use here Exchange method  ::::");
			Employee body = exchange.getBody();
			System.out.println(body);
		}
		
		
		
		System.out.println("=====".repeat(30));
		System.out.println("Enter the Employee Full data here ");
		Employee empBody = new Employee(null,"vishal singh","vishal@gmail.com",9000.0);


		
		//		HttpEntity is used to send the entity body to the server side 
		HttpEntity<Employee> requestEntity = new HttpEntity<>(empBody);  
		/*
		 * @ApplicationUntil.POST_EMP_URL is for the send the get request 
		 * @HttpMethod  is used to tell which type method send like POST GET DELET PUT etc...
		 * @requestEntity ::::  that body send in the HttpEntity we should send it into the exchange method in the form of requestEntity 
		 * @Employee.class :::: is the Response type we are sending 
		 */
		ResponseEntity<Employee> exchange2 =   restTemplate.exchange(
								ApplicationUtils.POST_EMP_URL,
								HttpMethod.POST, 
								requestEntity, 
								Employee.class
								);
		
		HttpStatusCode statusCode3 = exchange2.getStatusCode();
		if(statusCode.is4xxClientError()){
		System.out.println("Conflict: this Employee already exist!!!");
		}else {		
		System.out.println("Created EMployee and save intot the DB ");
		System.out.println("Post Employee details ::::"+exchange2.getBody());
		}
		} catch (RestClientException e) {
			System.out.println("Error Fetching employee ::::" + e.getMessage());
		} catch (Exception e) {
			System.out.println("UnExpected Error ::::" + e.getMessage());
		}
		
	}

}


/*
 * 
 spring boot using which Spring framework using internally let see 
 
| SB Version| Spring Framework Version 	| Notes                                            				|
| ------------| -------------------------------- | ------------------------------------------------ |
| 3.0.x         | 6.0.x										| First version using Jakarta EE (jakarta.\*)    |
| 3.1.x          | 6.0.x										| Same as 3.0.x with minor updates              |
| 3.2.x         | 6.1.x 										| Adds more support for observability (Micrometer) |
| 3.4.x		  | **6.1.x**								| Stable and production-grade                      |
| **3.5.0**   | **6.1.6** (or newer in patch) 	| Latest (as of May 2025)                          |


Here’s a quick and clear overview of the **key features of Spring Boot 3.4.5**, released in **April 2025**, built on **Spring Framework 6.1.x**:

---

## 🚀 Spring Boot 3.4.5 – Key Features & Highlights
===================================
| **Category**                    				| **Details**                                                                                        |
| ---------------------------------------- | -------------------------------------------------------------------------------------------------- |
| ✅ **Java Support**              			| Requires **Java 17 or higher**                                                                     											|
| 🔁 **Spring Framework**         		| Uses **Spring Framework 6.1.x**                                                                    											|
| 📦 **Jakarta EE 10**            			| Uses `jakarta.*` (not `javax.*`) namespaces                                                        										|
| 🧠 **Spring AI Integration**    		| Early support for **Spring AI** projects (experimental)                                            								|
| 📊 **Observability**            			| Micrometer 1.12+, Micrometer Tracing 1.2+ included<br>Native support for distributed tracing       		|
| 🧪 **Testing Enhancements**     	| Improved support for `@DataMongoTest`, WebTestClient, and Testcontainers                           				|
| 🔒 **Security**                 				| Based on **Spring Security 6.2**<br>Improved OAuth2 login/logout handling                          				|
| ⏱ **Startup Time Optimized**    	| Faster startup using lighter default classpath scanning and lazy initialization                    						|
| 🌐 **RestClient API**           			| Introduced `RestClient` (alternative to RestTemplate/WebClient)<br>More fluent, modern HTTP client 	|
| 🛠 **Build Tool Support**       		| Works with Maven 3.9+, Gradle 8.x                                                                  										|
| 🧩 **Spring Init Enhancements** 	| Better support for programmatic configuration (`ApplicationContextInitializer`)                    					|
| 🧼 **Cleaner Logging**          		| More readable default logs, new JSON logging format option                                         						|

---

Spring boot 3.4.5 about the feature what new come and remove 

## 🔍 Notable Removals or Changes

* ❌ `getStatusCodeValue()` (from `ResponseEntity`) is deprecated in favor of `getStatusCode()`
* ❌ `RestTemplate` is **not removed**, but newer APIs like `RestClient` are preferred

---

## 🆕 Code Example: `RestClient` in Spring Boot 3.4.5

```java
RestClient client = RestClient.create();
Employee emp = client.get()
    .uri("http://localhost:8080/api/employee/{id}", 101)
    .retrieve()
    .body(Employee.class);
```

---

## ✅ When to Use Spring Boot 3.4.5?

* For **new projects** needing **long-term stability**
* When you're using **Java 17/21**
* When you need **latest Spring 6.1 features** but not bleeding-edge 3.5.0

---

Would you like a complete Spring Boot 3.4.5 starter project with `RestClient`, `ApplicationRunner`, and testing setup?







 */



