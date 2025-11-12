package com.smartmeetingsummarizer;

import org.springframework.stereotype.Service;

@Service
public class TranscriptionService {

    public String transcribeAudio(byte[] audioData) {
        // TODO: Implement actual audio transcription using Whisper / OpenAI Speech API
        // For now, return a dummy transcription
        return "This is a dummy transcription of the meeting audio.";
    }
}