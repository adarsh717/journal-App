package com.adarsh.journal.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.Map;

@Service
public class ElevenLabsService {

    @Value("${elevenlabs.api-key}")
    private String apiKey;

    @Value("${elevenlabs.voice-id}")
    private String voiceId;

    private final RestClient restClient =
            RestClient.create();

    public byte[] generateSpeech(String text) {

        return restClient.post()
                .uri("https://api.elevenlabs.io/v1/text-to-speech/"
                        + voiceId + "?output_format=mp3_44100_128")
                .header("xi-api-key", apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.parseMediaType("audio/mpeg"))
                .body(Map.of(
                        "text", text,
                        "model_id", "eleven_multilingual_v2"
                ))
                .retrieve()
                .body(byte[].class);
    }
}