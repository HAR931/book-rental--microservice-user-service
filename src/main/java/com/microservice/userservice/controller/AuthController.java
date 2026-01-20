package com.microservice.userservice.controller;


import com.microservice.userservice.DTO.LoginDTO;
import com.microservice.userservice.DTO.RegisterDTO;
import com.microservice.userservice.JwtUtill.JwtUtil;
import com.microservice.userservice.Model.User;
import com.microservice.userservice.Repo.UserRepo;
import com.microservice.userservice.service.UserService;
import jakarta.validation.Valid;
import jdk.jfr.Registered;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final UserRepo userRepo;

    @PostMapping("/register")
    public ResponseEntity<String>register(@RequestBody @Valid RegisterDTO registerDTO){

        String phone = registerDTO.getPhoneNumber();
        String email = registerDTO.getEmail();

        if (userRepo.findByEmail(email)!=null) {
            return new ResponseEntity<>("Email already exists", HttpStatus.CONFLICT);
        }

        if (userRepo.findByPhoneNumber(phone)!=null) {
            return new ResponseEntity<>("Phone number already exists", HttpStatus.CONFLICT);
        }
        userService.register(registerDTO);
        return new ResponseEntity<>("You are registered successfully", HttpStatus.CREATED);
    }

    @PostMapping("/login")

    public ResponseEntity<?>login(@RequestBody @Valid LoginDTO loginDTO){

        String email = loginDTO.getEmail();
        String password=loginDTO.getPassword();

        User user=userRepo.findByEmail(email);

        if(user==null){
            return new ResponseEntity<>("User not Registered",HttpStatus.UNAUTHORIZED);
        }

        if(!passwordEncoder.matches(password,user.getPassword())){
            return new ResponseEntity<>("Incorrect Password",HttpStatus.UNAUTHORIZED);
        }

        Integer userId=user.getId();

        String role = user.getRole().name();

        String token=jwtUtil.generateToken(email,role,userId);

        return ResponseEntity.ok(Map.of("token",token));
    }

}
