package com.example.rpo.controller;

import com.example.rpo.entity.Region;
import com.example.rpo.repository.RegionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/test/regions")
@RequiredArgsConstructor
public class TestController {

    private final RegionRepository regionRepository;

    @PostMapping
    public Mono<Region> create() {
        Region region = new Region();
        region.setCode("EUR");
        region.setName("Europe");
        return regionRepository.save(region);
    }

    @GetMapping
    public Flux<Region> getAll() {
        return regionRepository.findAll();
    }
}
