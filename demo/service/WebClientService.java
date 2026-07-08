package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo.dto.UserDto2;
import com.example.demo.dto.UserDto3;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class WebClientService {
	
	private final WebClient webClient;

	public Mono<UserDto2> getUser(String userId) {
		//System.out.println("########################### Call Web Client 1");
	    return webClient.get()
	        .uri("/users/{id}", userId)
	        .retrieve()
	        .bodyToMono(UserDto2.class);
	}
	
	public Mono<UserDto3> getUser2(String userId) {
		//System.out.println("########################### Call Web Client 2");
	    return webClient.get()
				//.uri("/users/dto32", userId)
	    		 .uri("/users/{id}", userId)
	        .retrieve()
	        .bodyToMono(UserDto3.class);
	}
}
