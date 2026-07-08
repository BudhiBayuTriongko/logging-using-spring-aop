package com.example.demo.service.impl;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import com.example.demo.service.EncapsulationService;

import reactor.core.publisher.Mono;

@Service
@ConditionalOnProperty(
    name = "feature.encapsulation.v3.enabled",
    havingValue = "true"
)
public class CEncapsulationService implements EncapsulationService{

	@Override
	public Mono<String>  testEncapsulation() {
		// TODO Auto-generated method stub
		return Mono.just("c");
	}
	
	@Override
	public String code() {
		return "c";
	}

}
