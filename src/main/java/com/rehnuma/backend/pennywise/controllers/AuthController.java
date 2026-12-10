package com.rehnuma.backend.pennywise.controllers;

import com.rehnuma.backend.pennywise.annotation.LogActivity;
import com.rehnuma.backend.pennywise.dto.AuthResponse;
import com.rehnuma.backend.pennywise.dto.LoginRequest;
import com.rehnuma.backend.pennywise.dto.RegistrationRequest;
import com.rehnuma.backend.pennywise.model.User;
import com.rehnuma.backend.pennywise.services.JwtService;
import com.rehnuma.backend.pennywise.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;


    public AuthController(UserService userService, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @LogActivity
    @PostMapping("/sign-up")
    ResponseEntity<User> signUp(@RequestBody @Valid RegistrationRequest request) {


        User savedUser = userService.save(request);
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/sign-in")
    ResponseEntity<AuthResponse> signIn(@RequestBody @Valid LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.username(), loginRequest.password()));

        if (!(authentication.getPrincipal() instanceof User user)) {
            throw new IllegalStateException(("Unknown user principal type: " + authentication.getPrincipal()));
        }

        String accessToken = jwtService.generateAccessToken(user.getUsername(), user.getRole().name());
        String refreshToken = jwtService.generateRefreshToken(user.getUsername());

        return ResponseEntity.ok(new AuthResponse(
                accessToken,
                refreshToken,
                user.getRole().name()
        ));
    }

}
