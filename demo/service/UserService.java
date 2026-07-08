package com.example.demo.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.demo.dto.UserDto;
import com.example.demo.dto.UserDto2;
import com.example.demo.dto.UserDto3;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.UserRepository;

import lombok.AllArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final WebClientService webClientService;

    public Flux<UserDto> getAllUsers() {
        return userRepository.findAll()
                .map(userMapper::toDto)
                .map(userDto -> {
                  
                    UserDto2 u2 = new UserDto2();
                    u2.setEmail("tttttt@gmail.com");
                    u2.setId(122222);
                    u2.setName("xxxxx");

                    userDto.setUserDto2(u2);

                    return userDto;
                });
    }

    public Mono<UserDto> getUserById(String id) {
        return userRepository.findById(id)
                .map(userMapper::toDto)
                .map(userDto -> {
                  
                    UserDto2 u2 = new UserDto2();
                    u2.setEmail("tttttt@gmail.com");
                    u2.setId(122222);
                    u2.setName("xxxxx");

                    userDto.setUserDto2(u2);

                    return userDto;
                });
    }


    public Mono<UserDto> createUser(UserDto dto) {
        User user = userMapper.toEntity(dto);
        return userRepository.save(user)
                .map(userMapper::toDto);
    }

    public Mono<Void> deleteUser(String id) {
        return userRepository.deleteById(id);
    }

    public Flux<UserDto> searchUsers(String name) {
        return userRepository.findByNameContainingIgnoreCase(name)
                .map(userMapper::toDto);
    }
    
    public Mono<UserDto3> testWebClient (){
    	return webClientService.getUser("1")
    		    .flatMap(resp1 ->
    		    webClientService.getUser2(String.valueOf(resp1.getId()))
    		    );
    }
    
    public Mono<Void> testWebClient2 (){
    	return webClientService.getUser("1")
    		    .flatMap(resp1 ->
    		    webClientService.getUser2(String.valueOf(resp1.getId()))
    		    ).then();
    }
    
  
    
    private Mono <Map<String, Object>> testWFromCallable(String a, String b){
    	Map <String, Object> map = new HashMap<String, Object>();
    			map.put("ini-a", a);
    	map.put("ini-b", b);
    	return Mono.just(map);
    }
}

