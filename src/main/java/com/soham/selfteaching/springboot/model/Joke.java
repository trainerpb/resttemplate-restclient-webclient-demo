package com.soham.selfteaching.springboot.model;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
public class Joke {
    private int id;
    private String type;
    private String setup;
    private String punchline;

}
