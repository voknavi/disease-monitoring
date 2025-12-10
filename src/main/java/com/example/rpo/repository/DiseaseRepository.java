package com.example.rpo.repository;

import com.example.rpo.entity.Disease;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiseaseRepository extends ReactiveCrudRepository<Disease, Long> {
}
