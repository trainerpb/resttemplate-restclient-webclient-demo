package com.soham.selfteaching.springboot.service;

import com.soham.selfteaching.springboot.model.Joke;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service

@Slf4j
public class JokeService {

    RestClient restClient = RestClient.builder().baseUrl("https://official-joke-api.appspot.com")

            .build();

    public String getJoke() {
        String joke = restClient.get().uri("/random_joke").retrieve().body(String.class);
        log.info("Joke fetched: {}", joke);
        return joke;
    }

    public Joke getJoke_v2() {
        Joke joke = restClient.get().uri("/random_joke").retrieve().body(Joke.class);
        log.info("Joke fetched: {}", joke);
        return joke;
    }
}
