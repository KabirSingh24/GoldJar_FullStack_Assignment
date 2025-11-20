package com.example.task3.service;

import com.example.task3.auth.JwtService;
import com.example.task3.dto.UserDto;
import com.example.task3.dto.UserResponseDto;
import com.example.task3.model.User;
import com.example.task3.repo.UserRepo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;

    @Autowired
    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;


    public UserDto register(@Valid UserDto userDto) {
        User currUser=userRepo.findByEmail(userDto.getEmail());
        if(currUser!=null){
            throw new RuntimeException("User already exists");
        }
        User user=User.builder()
                        .email(userDto.getEmail())
                        .password(passwordEncoder.encode(userDto.getPassword()))
                .build();
        userRepo.save(user);
        return UserDto.builder().email(userDto.getEmail()).password(user.getPassword()).build();
    }

    public UserResponseDto login(@Valid UserDto userDto){
        User user=userRepo.findByEmail(userDto.getEmail());
        if(user==null){
            throw new IllegalArgumentException("User Not Found");
        }
        if(!passwordEncoder.matches(userDto.getPassword(),user.getPassword())){
            throw new IllegalArgumentException("Password inCorrect");
        }
        String token=jwtService.generateToken(user);
        user.setToken(token);
        userRepo.save(user);
        return UserResponseDto.builder().email(userDto.getEmail()).password(user.getPassword()).token(token).build();
    }
}
