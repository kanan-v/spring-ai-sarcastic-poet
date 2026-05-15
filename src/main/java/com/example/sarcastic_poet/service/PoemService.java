package com.example.sarcastic_poet.service;

import com.example.sarcastic_poet.PoemResponse;
import lombok.RequiredArgsConstructor;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PoemService {

    private final ChatClient chatClient;


    public PoemResponse generatePoem(String topic, String lang){
        String prompt = """
                You are a sarcastic poet.

                Write a sarcastic poem about: %s

                Language: %s

                Return:
                - title
                - poem_text
                - rhyme_scheme

                Keep poem short.
                """.formatted(topic, lang);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(PoemResponse.class);
    }
}
