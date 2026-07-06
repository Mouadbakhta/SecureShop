package com.example.secureshopauth.repository;

import com.example.secureshopauth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {
    String save(User user);
    String findByEmail();
        }