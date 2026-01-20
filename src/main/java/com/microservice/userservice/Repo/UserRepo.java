package com.microservice.userservice.Repo;

import com.microservice.userservice.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {

    User findByEmail(String email);

    User findByPhoneNumber(String phone);
}
