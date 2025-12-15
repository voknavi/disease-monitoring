package com.example.rpo.controller;


import com.example.rpo.dto.*;
import com.example.rpo.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public Mono<ResponseEntity<String>> register(@RequestBody RegisterRequest req) {
        return authService.register(req)
                .map(r -> ResponseEntity.ok("User registered"))
                .onErrorResume(e -> Mono.just(ResponseEntity.badRequest().body(e.getMessage())));
    }

    @PostMapping("/login")
    public Mono<ResponseEntity<AuthResponse>> login(@RequestBody AuthRequest req) {
        return authService.login(req)
                .map(token -> ResponseEntity.ok(new AuthResponse(token)))
                .onErrorResume(e -> Mono.just(ResponseEntity.status(401).build()));
    }
}
