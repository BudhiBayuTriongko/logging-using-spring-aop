package com.example.demo.controller;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.UserDto;
import com.example.demo.dto.UserDto3;
import com.example.demo.service.EncapsulationFascade;
import com.example.demo.service.UserService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/encapsulation")
public class EncapsulationController {

    private final EncapsulationFascade encapsulationFascade;

    public EncapsulationController(EncapsulationFascade encapsulationFascade) {
        this.encapsulationFascade = encapsulationFascade;
    }


    @PostMapping("")
    public Mono<String> getById(@RequestBody Map<String, Object> data) {
        return encapsulationFascade.process(String.valueOf(data.get("code")));
    }

}
