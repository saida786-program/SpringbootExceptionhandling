package com.exceptionHandling;

import java.util.Base64;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;


@SpringBootApplication
public class ExceptionHandlingApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExceptionHandlingApplication.class, args);
		
	
		//calling api to secure api using resttemplate using exchange method.
		String url="http://localhost:100/msg";
		
		HttpHeaders h=new HttpHeaders();
//		h.setBasicAuth("123","123"); //bydeault method to pass usernm and pwd.
		
		h.set("Authorization", "Basic "+Base64.getEncoder().encodeToString("123:123".getBytes()));
		
		HttpEntity<String> e=new HttpEntity<String>(h);
		
		ResponseEntity<String> res = new RestTemplate().exchange(url, HttpMethod.GET,e,String.class);
		
		System.out.println(res.getBody());
		
		
		//using webclient
		
		/*🔹 What this does:
			- Creates a WebClient instance with:
			- baseUrl: All requests will be made relative to http://localhost:100.
			- Authorization header: You're manually setting a Basic Authentication header.
			- "123:123" is your username and password.
			- It's encoded in Base64 to form the required format for Basic Auth.
			- The final header looks like
			--Authorization: Basic MTIzOjEyMw== */

		WebClient clint = WebClient.builder()
									.baseUrl("http://localhost:100")
//									.defaultHeaders(r->r.setBasicAuth("123","123"))
									.defaultHeaders(n->n.set("Authorization", "Basic "+Base64.getEncoder().encodeToString("123:123".getBytes())))
									.build();
		
		/*🔹 What this does:
			- Sends a GET request to http://localhost:100/greet.
			- Uses .retrieve() to get the response.
			- Converts the response body to a Mono<String>.
			- .block() waits for the response and extracts the actual String value synchronously.*/

		String response = clint.get()
								.uri("/greet")
								.retrieve()
								.bodyToMono(String.class)
								.block();
		
		System.out.println(response);
		
	}

}
