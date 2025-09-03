package com.babydevcode.consumo_apis.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {

    @Bean("template")
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }

    @Bean("rest")
    public RestClient restClient(RestClient.Builder builder) {
        return builder
                .baseUrl("https://api.magicthegathering.io/v1/")
                .build();
    }
}
