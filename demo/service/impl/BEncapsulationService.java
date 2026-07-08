package com.example.demo.service.impl;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import com.example.demo.service.EncapsulationService;

import reactor.core.publisher.Mono;

@Service
@ConditionalOnProperty(
    name =  "feature.encapsulation.v2.enabled",
    havingValue  = "true"
)
public class BEncapsulationService implements EncapsulationService{

	@Override
	public Mono<String>  testEncapsulation() {
		// TODO Auto-generated method stub
		return Mono.just("b");
	}
	
	@Override
	public String code() {
		return "b";
	}

}
