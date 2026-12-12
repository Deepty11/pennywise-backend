package com.rehnuma.backend.pennywise.services;

import com.rehnuma.backend.pennywise.Exception.ResourceAlreadyExistException;
import com.rehnuma.backend.pennywise.dto.RegistrationRequest;
import com.rehnuma.backend.pennywise.model.Role;
import com.rehnuma.backend.pennywise.model.User;
import com.rehnuma.backend.pennywise.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    public User save(RegistrationRequest request) {
        if(userRepository.existsByUsername(request.username())) {
            throw new ResourceAlreadyExistException("Username is already taken");
        }

        if(userRepository.existsByEmail(request.email())) {
            throw new ResourceAlreadyExistException("Email is already taken");
        }
        User user = new User(
                request.firstName(),
                request.lastName(),
                request.username(),
                request.email(),
                new BCryptPasswordEncoder().encode(request.password()),
                Role.ROLE_USER);

        return userRepository.save(user);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }
}
