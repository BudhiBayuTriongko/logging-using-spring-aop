package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.UserDto;
import com.example.demo.dto.UserDto3;
import com.example.demo.service.GeneralService;
import com.example.demo.service.UserService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/general")
public class GeneralController {

    private final GeneralService generalService;

    public GeneralController(GeneralService userService) {
        this.generalService = userService;
    }

    @GetMapping
    public Flux<UserDto> getAll() {
        return generalService.getAllUsers();
    }

    @GetMapping("/{id}")
    public Mono<UserDto> getById(@PathVariable String id) {
        return generalService.getUserById(id);
    }

    @PostMapping
    public Mono<UserDto> create(@RequestBody UserDto dto) {
        return generalService.createUser(dto);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return generalService.deleteUser(id);
    }

    @GetMapping("/search")
    public Flux<UserDto> search(@RequestParam String name) {
        return generalService.searchUsers(name);
    }
    
    @GetMapping("/dto3")
    public Mono<UserDto3> test(@RequestParam String name) {
        return generalService.testWebClient();
    }
    
    @GetMapping("/dto32")
    public Mono<Void> test2(@RequestParam String name) {
        return generalService.testWebClient2();
    }
    
	/*
	 * @GetMapping("/{id}") public Mono<UserDto> getById2(@PathVariable String id) {
	 * return generalService.getUserById2(id); }
	 */
}
