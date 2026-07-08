package com.example.demo.service;


import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class EncapsulationFascade {
	
	 private final EncapsulationResolver resolver;

	    public Mono<String> process( String code) {
	    	System.out.println("################## 1111111" + code + "###################");
	        return resolver.resolve(code).testEncapsulation();
	    }

}
