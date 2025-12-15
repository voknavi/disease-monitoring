package com.example.rpo.service;

import com.example.rpo.dto.*;
import com.example.rpo.entity.UserEntity;
import com.example.rpo.repository.RoleRepository;
import com.example.rpo.repository.UserRepository;
import com.example.rpo.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public Mono<String> register(RegisterRequest req) {
        int defaultRoleId = 1;

        return userRepository.findByUsername(req.getUsername())
                .flatMap(existing -> Mono.<String>error(new IllegalStateException("User exists")))
                .switchIfEmpty(
                        roleRepository.findById(defaultRoleId)
                                .switchIfEmpty(Mono.error(new IllegalArgumentException("Role not found")))
                                .flatMap(role -> {
                                    UserEntity u = new UserEntity();
                                    u.setUsername(req.getUsername());
                                    u.setPassword(passwordEncoder.encode(req.getPassword()));
                                    u.setRoleId(defaultRoleId); // <-- фикс

                                    return userRepository.save(u)
                                            .map(saved -> "ok");
                                })
                );
    }


    public Mono<String> login(AuthRequest req) {
        return userRepository.findByUsername(req.getUsername())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Invalid credentials")))
                .flatMap(user -> {
                    if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
                        return Mono.error(new IllegalArgumentException("Invalid credentials"));
                    }
                    return roleRepository.findById(user.getRoleId())
                            .map(role -> {
                                List<String> roles = List.of(role.getName());
                                return jwtUtil.generateToken(user.getUsername(), roles);
                            });
                });
    }
}
