package com.example.sarcastic_poet.controller;

import com.example.sarcastic_poet.PoemResponse;
import com.example.sarcastic_poet.service.PoemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PoemController {

    @Autowired
    private PoemService poemService;


    @GetMapping("/poem")
    public PoemResponse poem(
            @RequestParam String topic,
            @RequestParam(defaultValue = "en") String lang
    ) {
        return poemService.generatePoem(topic, lang);
    }
}
