package com.example.stage.service;

import com.example.stage.config.JwtService;
import com.example.stage.dto.AuthResponse;
import com.example.stage.dto.LoginRequest;
import com.example.stage.dto.RegisterRequest;
import com.example.stage.entities.Personne;
import com.example.stage.entities.Role;
import com.example.stage.repository.PersonneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final PersonneRepository personneRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Autowired
    public AuthService(
            PersonneRepository personneRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            AuthenticationManager authenticationManager
    ) {
        this.personneRepository = personneRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public AuthResponse register(RegisterRequest request) {
        Personne user = new Personne();
        user.setNom(request.getNom());
        user.setPrenom(request.getPrenom());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() != null ? request.getRole() : Role.UTILISATEUR);

        personneRepository.save(user);
        String token = jwtService.generateToken(user);
        return new AuthResponse(token); // Utilise le constructeur avec paramètre
    }

    public AuthResponse authenticate(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        Personne user = personneRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        String token = jwtService.generateToken(user);
        return new AuthResponse(token); // Utilise le constructeur avec paramètre
    }
}