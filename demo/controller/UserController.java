package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.UserDto;
import com.example.demo.dto.UserDto3;
import com.example.demo.service.UserService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public Flux<UserDto> getAll() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public Mono<UserDto> getById(@PathVariable String id) {
        return userService.getUserById(id);
    }

    @PostMapping
    public Mono<UserDto> create(@RequestBody UserDto dto) {
        return userService.createUser(dto);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return userService.deleteUser(id);
    }

    @GetMapping("/search")
    public Flux<UserDto> search(@RequestParam String name) {
        return userService.searchUsers(name);
    }
    
    @GetMapping("/dto3")
    public Mono<UserDto3> test(@RequestParam String name) {
        return userService.testWebClient();
    }
    
    @GetMapping("/dto32")
    public Mono<Void> test2(@RequestParam String name) {
        return userService.testWebClient2();
    }
}
