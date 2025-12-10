package com.example.rpo.repository;

import com.example.rpo.entity.Region;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegionRepository extends ReactiveCrudRepository<Region, String> {
}
