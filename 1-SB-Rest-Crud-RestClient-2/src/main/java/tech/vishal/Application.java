package tech.vishal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.http.converter.xml.MappingJackson2XmlHttpMessageConverter;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	
//	@Bean
//	public RestClient restClient() {
//	    return RestClient.builder()
//	            .messageConverters(converters -> {
//	                converters.add(new MappingJackson2XmlHttpMessageConverter());
//	                converters.add(new MappingJackson2HttpMessageConverter()); // for JSON fallback
//	            })
//	            .build();
//	}


	
	
	
}
