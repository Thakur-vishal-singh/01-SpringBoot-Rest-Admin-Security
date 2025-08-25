//package tech.vishal.runner;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.ApplicationArguments;
//import org.springframework.boot.ApplicationRunner;
//import org.springframework.http.HttpEntity;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.HttpStatusCode;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Component;
//import org.springframework.web.client.HttpClientErrorException;
//import org.springframework.web.client.HttpServerErrorException;
//import org.springframework.web.client.RestTemplate;
//
//import tech.vishal.model.Employee;
//import tech.vishal.util.ApplicationUtil;
//
//@Component
//public class MyApplicationRunner implements ApplicationRunner {
//
//	@Autowired
//	RestTemplate restTemplate;
//	
//	
//	@Override
//	public void run(ApplicationArguments args) throws Exception {
//
//		
//			if(!args.containsOption("empId")) {
//				System.out.println("Please provide --empId as Command-Line argument.");
//				return;
//			}
//			
//			Integer empId = Integer.valueOf(args.getOptionValues("empId").get(0));
//			String empName = args.getOptionValues("empName").get(0);
//			String empEmail = args.getOptionValues("empEmail").get(0);
//			Double empSal = Double.valueOf(args.getOptionValues("empSal").get(0));
//			
//			
//// Example using GET
////			Employee emp = restTemplate.getForObject(
////					ApplicationUtil.GET_EMP_BY_ID_URL,
////					Employee.class, 
////					empId
////					);
//			
////			System.out.println("GET:  Employee fetched ::::"+emp);
//			
//			
////			for deleting the user from the front 
////			restTemplate.exchange(ApplicationUtil.DELETE_EMP_URL,HttpMethod.DELETE,HttpEntity.EMPTY,Void.class,empId);
//			
//			
//			
////			Employee newEmp = new Employee(null, empName,empEmail, empSal);
//			Employee newEmp = new Employee();
//			newEmp.setEmail(empEmail);
//			newEmp.setEName(empName);
//			newEmp.setSal(empSal);
//			
//			if(newEmp!=null) {
//			HttpHeaders header = new HttpHeaders();
//			header.setContentType(MediaType.APPLICATION_JSON);// client application get the response in the json
//			header.setAccept(List.of(MediaType.APPLICATION_XML)); // we will get the response from the server in the xml 
//			
//			HttpEntity<Employee> requestEntity = new HttpEntity<>(newEmp, header);			
//			
//			ResponseEntity<Employee> response = restTemplate.exchange(
//					ApplicationUtil.POST_EMP_SEND_URL,
//					HttpMethod.POST,
//					requestEntity,
//					Employee.class
//					);
//			HttpStatusCode statusCode = response.getStatusCode();
//			if(statusCode.is4xxClientError()) {
//				System.out.println("Conflict: this Employee already exist!!!");
//			}else {
//				System.out.println("Created EMployee and save intot the DB ");
//				System.out.println("Post Employee details ::::"+response.getBody());
//			}
//			}
//			
//			try {
////			url, method type, response if we want to send post put, filed set class, input if we want to send it in get  
//			ResponseEntity<Employee> exchange = restTemplate.exchange(
//						ApplicationUtil.GET_EMP_BY_ID_URL,
//						HttpMethod.GET,
//						null,
//						Employee.class,
//						1
//					);
//			
//			HttpStatusCode statusCode2 = exchange.getStatusCode();
//			
//			if(statusCode2.is2xxSuccessful()) {
//				System.out.println("Employee data getting ");
//				System.out.println(exchange.getBody());
//			}
//			}
//			catch(HttpClientErrorException | HttpServerErrorException ex) {
//				System.out.println("Error Response ::::"+ex.getStatusCode());
//				System.out.println("Body ::::"+ex.getResponseBodyAsString());
//			}
//			
//		
//	}
//
//}
package tech.vishal.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

import tech.vishal.model.Employee;
import tech.vishal.util.ApplicationUtil;

@Component
public class MyApplicationRunner implements ApplicationRunner {

    @Autowired
    RestTemplate restTemplate;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        // Get argument values safely
        List<String> empIdList = args.getOptionValues("empId");
        List<String> empNameList = args.getOptionValues("empName");
        List<String> empEmailList = args.getOptionValues("empEmail");
        List<String> empSalList = args.getOptionValues("empSal");

        boolean hasPostArgs = empNameList != null && empEmailList != null && empSalList != null &&
                              !empNameList.isEmpty() && !empEmailList.isEmpty() && !empSalList.isEmpty();

  

        // If POST arguments are present, make POST call
        if (hasPostArgs) {
            String empName = empNameList.get(0);
            String empEmail = empEmailList.get(0);
            Double empSal = Double.valueOf(empSalList.get(0));

            Employee newEmp = new Employee();
            newEmp.setEName(empName);
            newEmp.setEmail(empEmail);
            newEmp.setSal(empSal);

            HttpHeaders header = new HttpHeaders();
            header.setContentType(MediaType.APPLICATION_JSON);
            header.setAccept(List.of(MediaType.APPLICATION_XML));
            
            HttpEntity<Employee> requestEntity = new HttpEntity<>(newEmp, header);

            try {
                ResponseEntity<Employee> response = restTemplate.exchange(
                        ApplicationUtil.POST_EMP_SEND_URL,
                        HttpMethod.POST,
                        requestEntity,
                        Employee.class
                );

                HttpStatusCode statusCode = response.getStatusCode();
                if (statusCode.is4xxClientError()) {
                    System.out.println("Conflict: this Employee already exists!");
                } else {
                    System.out.println("Created Employee and saved into the DB.");
                    System.out.println("Posted Employee details: " + response.getBody());
                }

            } catch (HttpClientErrorException | HttpServerErrorException ex) {
                System.out.println("POST Error: " + ex.getStatusCode());
                System.out.println("Response body: " + ex.getResponseBodyAsString());
            }
        }

        
        
        
        boolean hasEmpId = empIdList != null && !empIdList.isEmpty();
        // If empId is present, make GET call
        if (hasEmpId) {
            Integer empId = Integer.valueOf(empIdList.get(0));

            try {
                ResponseEntity<Employee> exchange = restTemplate.exchange(
                        ApplicationUtil.GET_EMP_BY_ID_URL,
                        HttpMethod.GET,
                        null,
                        Employee.class,
                        empId
                );

                HttpStatusCode statusCode = exchange.getStatusCode();
                if (statusCode.is2xxSuccessful()) {
                    System.out.println("Fetched Employee data:");
                    System.out.println(exchange.getBody());
                }

            } catch (HttpClientErrorException | HttpServerErrorException ex) {
                System.out.println("GET Error: " + ex.getStatusCode().value());
                System.out.println("Response body: " + ex.getResponseBodyAsString());
            }
        }

        // If no args at all, print this:
        if (!hasPostArgs && !hasEmpId) {
            System.out.println("No arguments provided. POST/GET are optional.");
            System.out.println("Use --empId=1 to fetch employee or");
            System.out.println("--empName, --empEmail, --empSal to create a new employee.");
        }
    }
}
