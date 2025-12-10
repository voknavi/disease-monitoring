package com.example.rpo.controller;

import com.example.rpo.dto.LoadRequest;
import com.example.rpo.entity.Disease;
import com.example.rpo.service.DiseaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/disease")
public class DiseaseController {

    private final DiseaseService service;

    @PostMapping("/load")
    public Mono<ResponseEntity<String>> load(@RequestBody LoadRequest req, Authentication auth) {
        if (!auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("admin"))) {
            return Mono.just(ResponseEntity.status(403).body("Forbidden"));
        }
        return service.loadData(req)
                .thenReturn(ResponseEntity.ok("Data Loaded"));
    }

    @GetMapping
    public Flux<Disease> getAll() {
        return service.getAll();
    }
}
