package com.example.backend.model;

import lombok.Data;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Data
public class ChatMessage {
    private String sender;
    private String message;
    private String timestamp;

    public ChatMessage() {
        this.timestamp = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }
}
