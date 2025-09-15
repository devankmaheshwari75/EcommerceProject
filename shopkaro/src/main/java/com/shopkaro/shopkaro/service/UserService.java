package com.shopkaro.shopkaro.service;

import com.shopkaro.shopkaro.dto.UserRequest;
import com.shopkaro.shopkaro.dto.UserResponse;
import com.shopkaro.shopkaro.entities.User;
import com.shopkaro.shopkaro.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;


    public List<UserResponse> fetchAllUsers( ){
       return  userRepository.findAll().stream().map(this ::userToUserResponse ).collect(Collectors.toList());


    }

    public void addUser(UserRequest userRequest){
        User user  = this.userRequestToUser(userRequest);
        System.out.println("Mapped user: " + user);
        System.out.println("Mapped address: " + user.getAddress());
        userRepository.save(user);
    }

    public Optional<UserResponse> fetchUser(Long id){
        return userRepository.findById(id).map(this :: userToUserResponse);

    }

    public Boolean updateUser(Long id , UserRequest userRequest){
        return userRepository.findById(id)
                .map(existingUser -> {
                    // update fields
                    modelMapper.map(userRequest, existingUser);
                    userRepository.save(existingUser);
                    return true;
                })
                .orElse(false);


    }






//these are the dto mappers

    public User userRequestToUser(UserRequest userRequest){
        User user  = modelMapper.map(userRequest , User.class);
        return user;
    }


    public UserResponse userToUserResponse(User user){
        UserResponse userResponse = modelMapper.map(user ,UserResponse.class);
        return userResponse;

    }


}
