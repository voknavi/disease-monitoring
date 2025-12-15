package com.example.rpo.config;

import com.example.rpo.security.JwtSecurityContextRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtSecurityContextRepository securityContextRepository;

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
        http
                .csrf().disable()
                .httpBasic().disable()
                .formLogin().disable()

                // ✅ включаем CORS
                .cors().and()

                .securityContextRepository(securityContextRepository)
                .authorizeExchange()
                // ✅ разрешаем OPTIONS-запросы
                .pathMatchers(org.springframework.http.HttpMethod.OPTIONS, "/**").permitAll()
                .pathMatchers("/auth/**", "/actuator/**").permitAll()
                .pathMatchers("/disease").permitAll()
                .pathMatchers("/disease/**").permitAll()

                // если хочешь — можно открыть GET индикаторов
                .pathMatchers("/indicators").permitAll()

                .anyExchange().authenticated();

        return http.build();
    }


    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
