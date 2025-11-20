package com.example.task3.controller;


import com.example.task3.auth.JwtService;
import com.example.task3.dto.UserDto;
import com.example.task3.dto.UserResponseDto;
import com.example.task3.model.User;
import com.example.task3.repo.UserRepo;
import com.example.task3.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final UserRepo userRepo;
    private final JwtService jwtService;

    @Autowired
    private final PasswordEncoder passwordEncoder;


    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@Valid @RequestBody UserDto userDto){
        return ResponseEntity.ok(userService.register(userDto));
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> login(@Valid @RequestBody UserDto userDto){
        return ResponseEntity.ok(userService.login(userDto));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestParam String email){
        User user=userRepo.findByEmail(email);
        String token=jwtService.generateToken(user);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestParam String password,@RequestParam String token){
        String email=jwtService.getUsernameFromToken(token);
        User user=userRepo.findByEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        userRepo.save(user);
        return ResponseEntity.ok("Password Rest Successfully");
    }

}
