package com.example.rpo.controller;

import com.example.rpo.entity.Indicator;
import com.example.rpo.service.IndicatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/indicators")
@RequiredArgsConstructor
public class IndicatorController {

    private final IndicatorService indicatorService;

    @GetMapping
    public Flux<Indicator> getAll(Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("admin"));

        return isAdmin
                ? indicatorService.getAllAdmin()
                : indicatorService.getAllVisible();
    }

    private Mono<ResponseEntity<Object>> forbidden() {
        return Mono.just(ResponseEntity.status(403).body("Forbidden"));
    }

    @PostMapping
    public Mono<ResponseEntity<Object>> create(@RequestBody Indicator indicator, Authentication auth) {
        if (!isAdmin(auth)) return forbidden();
        return indicatorService.create(indicator).map(ResponseEntity::ok);
    }

    @PutMapping("/{code}")
    public Mono<ResponseEntity<Object>> update(
            @PathVariable String code,
            @RequestBody Indicator dto,
            Authentication auth) {
        if (!isAdmin(auth)) return forbidden();
        return indicatorService.update(code, dto).map(ResponseEntity::ok);
    }

    @DeleteMapping("/{code}")
    public Mono<ResponseEntity<Object>> delete(@PathVariable String code, Authentication auth) {
        if (!isAdmin(auth)) return forbidden();
        return indicatorService.delete(code).thenReturn(ResponseEntity.ok("Deleted"));
    }

    @PostMapping("/{code}/lock")
    public Mono<ResponseEntity<Object>> lock(@PathVariable String code, Authentication auth) {
        if (!isAdmin(auth)) return forbidden();
        return indicatorService.setLocked(code, true).map(ResponseEntity::ok);
    }

    @PostMapping("/{code}/unlock")
    public Mono<ResponseEntity<Object>> unlock(@PathVariable String code, Authentication auth) {
        if (!isAdmin(auth)) return forbidden();
        return indicatorService.setLocked(code, false).map(ResponseEntity::ok);
    }

    private boolean isAdmin(Authentication auth) {
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("admin"));
    }

}
