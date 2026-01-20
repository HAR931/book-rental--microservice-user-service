package com.microservice.userservice.DTO;


import com.microservice.userservice.Enum.Roles;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class RegisterDTO {

    @NotBlank
    String name;
    @NotBlank
    String password;
    @Email
    @NotBlank(message = "email must needed")
    String email;
    @NotBlank
    String phoneNumber;

}
