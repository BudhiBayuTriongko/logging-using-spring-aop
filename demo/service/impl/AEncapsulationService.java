package com.example.demo.service.impl;

import org.springframework.stereotype.Service;

import com.example.demo.service.EncapsulationService;

import reactor.core.publisher.Mono;

@Service
public class AEncapsulationService implements EncapsulationService{

	@Override
	public Mono<String>  testEncapsulation() {
		// TODO Auto-generated method stub
		return Mono.just("a");
	}
	
	@Override
	public String code() {
		return "a";
	}

}
