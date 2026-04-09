package com.example.backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository repo;

    public Response register(UserDTO dto) {

        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            return new Response(false, "Passwords do not match");
        }

        Optional<User> existing = repo.findByEmail(dto.getEmail());
        if (existing.isPresent()) {
            return new Response(false, "User already registered");
        }

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        repo.save(user);

        return new Response(true, "Registration successful");
    }

    public Response login(UserDTO dto) {

        Optional<User> user = repo.findByEmail(dto.getEmail());

        if (user.isEmpty()) {
            return new Response(false, "User not found");
        }

        if (!user.get().getPassword().equals(dto.getPassword())) {
            return new Response(false, "Invalid password");
        }

        return new Response(true, "Login successful");
    }
}