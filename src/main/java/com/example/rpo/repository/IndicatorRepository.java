package com.example.rpo.repository;

import com.example.rpo.entity.Indicator;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IndicatorRepository extends ReactiveCrudRepository<Indicator, String> {
}
