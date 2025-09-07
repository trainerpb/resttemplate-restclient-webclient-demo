package com.soham.selfteaching.springboot.controller;

import com.soham.selfteaching.springboot.model.Joke;
import com.soham.selfteaching.springboot.service.JokeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/jokes")
@Slf4j
@RequiredArgsConstructor
public class JokerController {
    // add Joke service here
    private final JokeService jokeService;
    private final JokeExchange jokeExchange;


    @GetMapping("/random")
    public String getRandomJoke() {
        return jokeService.getJoke();
    }

    @GetMapping("/random-delcrative")
    public String getRandomJokeAsStringDeclartiveWay() {
        return jokeExchange.getRandomJokeAsString();
    }

    @GetMapping("/random-delcrative-v2")
    public Joke getRandomJokeDeclartiveWay() {
        return jokeExchange.getRandomJoke();
    }


    @GetMapping(path="/random_v2", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Joke> getRandomJok_v2() {
        return ResponseEntity.ok( jokeService.getJoke_v2());
    }
}
