package com.bank.demo.service.self;

import com.bank.demo.dto.ResponseBankDTO;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class WebClientBankAdapter implements InternalBankClient{

    private final WebClient webClient;

    @Value("${server.port:8080}")
    private int port;

    @Override
    public ResponseBankDTO getById(Long id) {
        return webClient.get()
                .uri("http://localhost:" + port + "/banks/{id}", id)
                .retrieve()
                .bodyToMono(ResponseBankDTO.class)
                .block();
    }

    @Override
    public ResponseBankDTO getByUid(String uid) {
        return webClient.get()
                .uri("http://localhost:" + port + "/banks/uid/{uid}", uid)
                .retrieve()
                .bodyToMono(ResponseBankDTO.class)
                .block();
    }
}
