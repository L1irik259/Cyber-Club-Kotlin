package org.example.infrastructure.client

import org.springframework.stereotype.Component
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Bean

@Configuration
class WebClientConfig {

    @Bean
    fun webClient(): WebClient {
        return WebClient.builder()
            .baseUrl("https://api.ggbook.ru/extended")
            .build()
    }
}