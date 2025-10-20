package com.bank.demo.config;

import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;

import org.slf4j.Logger;

@Configuration
public class WebClientLoggingConfig {
    private static final Logger log = (Logger) LoggerFactory.getLogger("webclient");

    @Bean
    public ExchangeFilterFunction logRequest() {
        return ExchangeFilterFunction.ofRequestProcessor(req -> {
            log.info("webclient_request method={} url={} headers={}",
                    req.method(), req.url(), req.headers());
            return reactor.core.publisher.Mono.just(req);
        });
    }

    @Bean
    public ExchangeFilterFunction logResponse() {
        return ExchangeFilterFunction.ofResponseProcessor(res -> {
            log.info("webclient_response status={} headers={}",
                    res.statusCode(), res.headers().asHttpHeaders());
            return reactor.core.publisher.Mono.just(res);
        });
    }

    @Bean
    public WebClient webClient(WebClient.Builder builder,
                               ExchangeFilterFunction logRequest,
                               ExchangeFilterFunction logResponse) {
        return builder
                .filters(fs -> { fs.add(logRequest); fs.add(logResponse); })
                .build();
    }
}
