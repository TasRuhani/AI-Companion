package com.ai.companion.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record OllamaChatResponse(
        String model,
        ChatMessage message,
        boolean done,
        @JsonProperty("done_reason") String doneReason,
        @JsonProperty("prompt_eval_count") Integer promptEvalCount,
        @JsonProperty("eval_count") Integer evalCount
) {
    public OllamaChatResponse(String model, ChatMessage message, boolean done) {
        this(model, message, done, null, null, null);
    }
}