package com.soham.selfteaching.springboot.controller;

import com.soham.selfteaching.springboot.model.Joke;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange
public interface JokeExchange {

    @GetExchange("/random_joke")
    public String getRandomJokeAsString();

    @GetExchange("/random_joke")
    public Joke getRandomJoke();
}
