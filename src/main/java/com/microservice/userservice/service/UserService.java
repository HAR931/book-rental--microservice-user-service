package com.microservice.userservice.service;


import com.microservice.userservice.DTO.RegisterDTO;
import com.microservice.userservice.Enum.Roles;
import com.microservice.userservice.Model.User;
import com.microservice.userservice.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class UserService {

    private final  UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final KafkaProducerService kafkaProducerService;


    public void register(RegisterDTO registerDTO){

        String password=passwordEncoder.encode(registerDTO.getPassword());
        User user =new User();
        user.setUserName(registerDTO.getName());
        user.setEmail(registerDTO.getEmail());
        user.setPhoneNumber(registerDTO.getPhoneNumber());
        user.setPassword(password);
        user.setRole(Roles.USER);

        kafkaProducerService.sendBookAddedMessage(registerDTO.getPhoneNumber());

        userRepo.save(user);
    }

}
