package com.example.rpo.security;

import com.example.rpo.entity.UserEntity;
import com.example.rpo.repository.RoleRepository;
import com.example.rpo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ReactiveUserDetailsServiceImpl implements ReactiveUserDetailsService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    public Mono<UserDetails> findByUsername(String username) {
        return userRepository.findByUsername(username)
                .flatMap(user ->
                        roleRepository.findById(user.getRoleId())
                                .map(role -> {
                                    String roleName = role.getName(); // e.g. "ROLE_ADMIN"
                                    var auth = new SimpleGrantedAuthority(roleName);
                                    return User.withUsername(user.getUsername())
                                            .password(user.getPassword())
                                            .authorities(auth)
                                            .build();
                                })
                );
    }
}
