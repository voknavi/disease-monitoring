package com.example.rpo.service;

import com.example.rpo.entity.Indicator;
import com.example.rpo.repository.IndicatorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class IndicatorService {

    private final IndicatorRepository indicatorRepository;

    public Flux<Indicator> getAllVisible() {
        return indicatorRepository.findAll()
                .filter(ind -> Boolean.FALSE.equals(ind.getIsLocked()));
    }

    public Flux<Indicator> getAllAdmin() {
        return indicatorRepository.findAll();
    }

    public Mono<Indicator> create(Indicator indicator) {
        return indicatorRepository.save(indicator);
    }

    public Mono<Indicator> update(String code, Indicator newData) {
        return indicatorRepository.findById(code)
                .switchIfEmpty(Mono.error(new RuntimeException("Indicator not found")))
                .flatMap(ind -> {
                    ind.setName(newData.getName());
                    ind.setIsLocked(newData.getIsLocked());
                    return indicatorRepository.save(ind);
                });
    }

    public Mono<Void> delete(String code) {
        return indicatorRepository.deleteById(code);
    }

    public Mono<Indicator> setLocked(String code, boolean locked) {
        return indicatorRepository.findById(code)
                .switchIfEmpty(Mono.error(new RuntimeException("Indicator not found")))
                .flatMap(ind -> {
                    ind.setIsLocked(locked);
                    return indicatorRepository.save(ind);
                });
    }
}
