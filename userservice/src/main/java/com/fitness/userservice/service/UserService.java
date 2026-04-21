package com.fitness.userservice.service;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponseDto;
import com.fitness.userservice.model.User;
import com.fitness.userservice.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final ModelMapper modelMapper;
    private final UserRepository userRepository;


    public UserResponseDto getUserProfile(Long userId) {
            User user = userRepository.findById(userId).orElseThrow(()->new RuntimeException("User with given userName not found"));
            UserResponseDto userResponseDto = modelMapper.map(user,UserResponseDto.class);
            return  userResponseDto;
    }

    public UserResponseDto register(@Valid RegisterRequest registerRequest) {

        Optional<User> user1 = userRepository.findByEmail(registerRequest.getEmail());

        if(user1.isPresent()){
            throw new RuntimeException("User with given email already exists enter different email or login");
        }

        User user = modelMapper.map(registerRequest, User.class);
        log.info("I have been hit"+registerRequest);
        User registeredUser= userRepository.save(user);
        log.info("registered user"+registeredUser);
        UserResponseDto userResponseDto = modelMapper.map(registeredUser,UserResponseDto.class);
        return userResponseDto;

    }


}
