package com.shopkaro.shopkaro.controllers;

import com.shopkaro.shopkaro.dto.UserRequest;
import com.shopkaro.shopkaro.dto.UserResponse;
import com.shopkaro.shopkaro.repository.UserRepository;
import com.shopkaro.shopkaro.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        return new ResponseEntity<>(userService.fetchAllUsers() , HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public Optional<UserResponse> getUser(@PathVariable Long id){
        return userService.fetchUser(id);
    }
    @PostMapping

    public ResponseEntity<String> createUser(@RequestBody UserRequest userRequest){

        userService.addUser(userRequest);
        return ResponseEntity.ok("User added successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Boolean> updateUser(@PathVariable Long id, @RequestBody UserRequest updatedUserRequest) {

        Boolean updated = userService.updateUser(id, updatedUserRequest);
        return ResponseEntity.ok(updated);
    }
}
