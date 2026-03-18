package com.virtualstore.virtualbookstore.service;

import com.virtualstore.virtualbookstore.exception.EmailAlreadyExistsException;
import com.virtualstore.virtualbookstore.model.Role;
import com.virtualstore.virtualbookstore.model.User;
import com.virtualstore.virtualbookstore.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired
    private  UserRepo repo;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthService(UserRepo repo,BCryptPasswordEncoder passwordEncoder)
    {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public User resgisterUser(String name,String email,String password)
    {
        if(repo.existsByEmail(email))
        {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = User.builder()
                .name(name)
                .email(email)
                .password(passwordEncoder.encode(password))
                .role(Role.USER)
                .createdAt(LocalDateTime.now())
                .build();

        return repo.save(user);
    }

}
