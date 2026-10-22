package com.ai.companion.dto;

import java.util.List;

public record OllamaChatRequest(
        String model,
        List<ChatMessage> messages,
        boolean stream,
        Object format,
        Boolean think,
        Object options
) {
    public OllamaChatRequest(
            String model,
            List<ChatMessage> messages,
            boolean stream,
            Object format,
            Boolean think
    ) {
        this(model, messages, stream, format, think, null);
    }
}
