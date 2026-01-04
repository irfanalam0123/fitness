package org.example.fitnes.service;

import lombok.RequiredArgsConstructor;
import org.example.fitnes.dto.LoginRequest;
import org.example.fitnes.dto.RegisterRequest;
import org.example.fitnes.dto.UserResponse;
import org.example.fitnes.model.User;
import org.example.fitnes.model.UserRole;
import org.example.fitnes.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

   private final PasswordEncoder passwordEncoder;
    public UserResponse register(RegisterRequest request) {

        UserRole role=request.getRole() != null ? request.getRole():UserRole.USER;

        User user=User.builder()
                .email(request.getEmail())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build();

//        User user=new User(
//                null,
//                request.getEmail(),
//                request.getPassword(),
//                request.getFirstName(),
//                request.getLastName(),
//
//                Instant.parse("2025-12-28T10:30:00Z")
//                        .atZone(ZoneOffset.UTC)
//                        .toLocalDateTime(),
//
//
//                Instant.parse("2024-12-28T10:30:00Z")
//                        .atZone(ZoneOffset.UTC)
//                        .toLocalDateTime(),
//
//                List.of(),
//                List.of()
//                );

        User saveUser= userRepository.save(user);

        return mapToResponse(saveUser);

    }

    public UserResponse mapToResponse(User saveUser) {

        UserResponse response=new UserResponse();
        response.setId(saveUser.getId());
        response.setEmail(saveUser.getEmail());
        response.setPassword(saveUser.getPassword());
        response.setFirstName(saveUser.getFirstName());
        response.setLastName(saveUser.getLastName());
        response.setCreatedAt(saveUser.getCreatedAt());
        response.setUpdatedAt(saveUser.getUpdatedAt());
        return response;
    }

    public User authenticated(LoginRequest loginRequest) {
        User user=userRepository.findByEmail(loginRequest.getEmail());
        if(user ==null) throw new RuntimeException("invalid credintial");

        if(!passwordEncoder.matches(loginRequest.getPassword(),user.getPassword()))
            throw new RuntimeException("invalid credinatial");

        return user;

    }


}
