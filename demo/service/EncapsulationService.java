package com.example.demo.service;


import reactor.core.publisher.Mono;

public interface EncapsulationService {
	
	public Mono<String> testEncapsulation();
	public String code();

}
