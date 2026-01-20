package com.microservice.userservice.Model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.microservice.userservice.Enum.Roles;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Table(name = "users")

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    @Column(nullable = false)
    String userName;

    @Column(nullable = false)
    String password;

    @Column(nullable = false,unique = true)
    String email;

    @Column(nullable = false,unique = true)
    String phoneNumber;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    Roles role;
}
