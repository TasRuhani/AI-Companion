package com.ai.companion.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OllamaServiceTests {

    @Test
    void detectsRepliesThatEndMidThought() {
        assertTrue(OllamaService.looksIncomplete(
                "*I let out a short, breathless laugh that"));
    }

    @Test
    void acceptsRepliesEndingWithSentencePunctuation() {
        assertFalse(OllamaService.looksIncomplete("That is enough."));
        assertFalse(OllamaService.looksIncomplete("Really?"));
        assertFalse(OllamaService.looksIncomplete("\"I'm here.\""));
    }

    @Test
    void acceptsRepliesEndingWithClosedRoleplayFormatting() {
        assertFalse(OllamaService.looksIncomplete("*I smile softly.*"));
    }

    @Test
    void joinsContinuationWithoutMergingAdjacentWords() {
        StringBuilder answer = new StringBuilder("I laugh at that");

        OllamaService.appendContinuation(answer, " and look away.");

        assertTrue(answer.toString().contains("that and look"));
        assertFalse(answer.toString().contains("thatand"));
    }
}
