package com.example.rpo.service;

import com.example.rpo.client.GhoClient;
import com.example.rpo.dto.LoadRequest;
import com.example.rpo.entity.Disease;
import com.example.rpo.repository.DiseaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class DiseaseService {

    private final DiseaseRepository diseaseRepository;
    private final GhoClient ghoClient;

    public Mono<Void> loadData(LoadRequest request) {

        return diseaseRepository
                .deleteAll()
                .thenMany(ghoClient.loadByIndicator(request.getIndicatorCode()))
                .filter(d -> request.getCountryCode() == null ||
                        request.getCountryCode().equalsIgnoreCase(d.getCountryCode()))
                .filter(d -> request.getRegionCode() == null ||
                        request.getRegionCode().equalsIgnoreCase(d.getRegionCode()))
                .flatMap(diseaseRepository::save)
                .then();
    }


    public Flux<Disease> getAll() {
        return diseaseRepository.findAll();
    }
}