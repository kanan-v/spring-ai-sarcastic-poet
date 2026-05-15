package com.example.sarcastic_poet;

public record PoemResponse(
        String title,
        String poem_text,
        String rhyme_scheme
) {
}
