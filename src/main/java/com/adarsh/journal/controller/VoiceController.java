package com.adarsh.journal.controller;

import com.adarsh.journal.dto.VoiceRequest;
import com.adarsh.journal.service.ElevenLabsService;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/voice")
public class VoiceController {

    private final ElevenLabsService elevenLabsService;

    public VoiceController(ElevenLabsService elevenLabsService) {
        this.elevenLabsService = elevenLabsService;
    }

    @PostMapping(
            value = "/generate",
            produces = "audio/mpeg"
    )
    public ResponseEntity<byte[]> generateVoice(
            @RequestBody VoiceRequest request) {

        byte[] audio = elevenLabsService.generateSpeech(
                request.text()
        );

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("audio/mpeg"))
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=speech.mp3"
                )
                .body(audio);
    }
}