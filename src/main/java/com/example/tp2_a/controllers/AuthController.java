package com.example.tp2_a.controllers;

import com.example.tp2_a.models.UserApp;
import com.example.tp2_a.repositories.UserRepository;
import com.example.tp2_a.services.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserApp user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            return ResponseEntity.badRequest().body("Username deja existant");
        }

        userRepository.save(user);
        return ResponseEntity.ok("Utilisateur cree avec succes");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserApp loginRequest) {
        Optional<UserApp> userOptional = userRepository.findByUsername(loginRequest.getUsername());
        if (userOptional.isPresent() && userOptional.get().getPassword().equals(loginRequest.getPassword())) {
            String token = jwtService.generateToken(loginRequest.getUsername());
            return ResponseEntity.ok(token);
        }
        return ResponseEntity.status(401).body("Identifians incorrects");
    }

    @GetMapping("/verify-jwt/{jwt}")
    public ResponseEntity<Boolean> verifyJwt(@PathVariable String jwt) {
        boolean isValid = jwtService.validateToken(jwt);
        return ResponseEntity.ok(isValid);
    }
}
