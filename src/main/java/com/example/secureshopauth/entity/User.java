package com.example.secureshopauth.entity;


import com.example.secureshopauth.entity.Enum.Role;
import jakarta.persistence.*;

@Entity
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    @Column(unique = true)
    private String email;
    @Column(length = 8)
    private String passwrd;
    private Role role;
}
