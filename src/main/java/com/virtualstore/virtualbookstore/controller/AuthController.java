package com.virtualstore.virtualbookstore.controller;

import com.virtualstore.virtualbookstore.dto.LoginRequest;
import com.virtualstore.virtualbookstore.dto.RegisterRequest;
import com.virtualstore.virtualbookstore.model.User;
import com.virtualstore.virtualbookstore.security.JwtUtil;
import com.virtualstore.virtualbookstore.service.AuthService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    public  AuthService service;


    private final AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    public AuthController(AuthService service, AuthenticationManager authenticationManager) {
        this.service = service;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody RegisterRequest request)
    {
        User user = service.resgisterUser(
                request.getName(),
                request.getEmail(),
                request.getPassword()
        );

        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request)
    {
        System.out.println("LOGIN API HIT");
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
                ));
        String token = jwtUtil.generateToken(request.getEmail());
        return ResponseEntity.ok(Map.of("token ",token)
        );
    }
}
