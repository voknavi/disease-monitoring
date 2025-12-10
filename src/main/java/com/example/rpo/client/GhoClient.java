package com.example.rpo.client;

import com.example.rpo.entity.Disease;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@Component
@RequiredArgsConstructor
public class GhoClient {

    private final WebClient webClient;
    public Flux<Disease> loadByIndicator(String indicator) {
        return webClient.get()
                .uri("/" + indicator)
                .retrieve()
                .bodyToMono(GhoEnvelope.class)
                .flatMapMany(env -> Flux.fromIterable(env.getValue()))
                .map(GhoResponse::toDisease);
    }

}
