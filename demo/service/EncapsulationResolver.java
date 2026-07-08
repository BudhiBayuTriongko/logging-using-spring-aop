package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EncapsulationResolver {
	
	private final List<EncapsulationService> services;


	    public EncapsulationService resolve(String code) {
	    	System.out.println("##################" + code + "###################");
	    	
	    	services.forEach(s ->
	        System.out.println(">>> available service = " 
	            + s.getClass().getSimpleName() 
	            + " code=" + s.code())
	    );
	    	
	        return services.stream()
	                .filter(s -> s.code().equalsIgnoreCase(code))
	                .findFirst()
	                .orElseGet(() ->
	                        services.stream()
	                                .filter(s -> s.code().equals("a"))
	                                .findFirst()
	                                .orElseThrow(() ->
	                                        new IllegalStateException("Encapsulation v1 not found")
	                                )
	                );
	    }
	

}
