package com.example.rpo.repository;

import com.example.rpo.entity.Role;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

public interface RoleRepository extends R2dbcRepository<Role, Integer> {
    Mono<Role> findById(Integer id);
}
