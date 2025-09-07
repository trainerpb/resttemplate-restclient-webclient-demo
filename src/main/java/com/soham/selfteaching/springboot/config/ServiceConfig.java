package com.soham.selfteaching.springboot.config;

import com.soham.selfteaching.springboot.controller.JokeExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class ServiceConfig {
    @Bean
    public JokeExchange jokeExchange(){
        RestClient restClient = RestClient.builder()
                .baseUrl("https://official-joke-api.appspot.com")
                .build();

        HttpServiceProxyFactory factory = HttpServiceProxyFactory
                .builder()
                .exchangeAdapter(RestClientAdapter.create(restClient))
                .build();

        return factory.createClient(JokeExchange.class);

    }
}
