package tech.vishal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.http.converter.smile.MappingJackson2SmileHttpMessageConverter;
import org.springframework.http.converter.xml.MappingJackson2XmlHttpMessageConverter;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	
	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}
	
	
//	@Bean
//	public RestTemplate restTemplate() {
//	    RestTemplate restTemplate = new RestTemplate();
//	    restTemplate.getMessageConverters().add(new MappingJackson2XmlHttpMessageConverter());
//	    return restTemplate;
//	}

	
	
	
	@Bean
	public RestClient restClient() {
		return RestClient.builder()
				.messageConverters(converters->{
					converters.add(new MappingJackson2XmlHttpMessageConverter());
					converters.add(new MappingJackson2HttpMessageConverter());
				}).build();
	}
	
	
}
