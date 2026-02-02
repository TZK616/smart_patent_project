package com.example.smartpatentapplication;

import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import android.content.Context;

import org.junit.Test;

/**
 * Unit tests for the LLMFactory class.
 *
 * Verifies that LLM instances are correctly created based on type,
 * and that unsupported types throw appropriate exceptions.
 *
 * @author Jingwen Zhang
 */
public class LLMFactoryTest {
    @Test
    public void testCreateGeminiLLM_ReturnsCorrectInstance() {
        // Mock Context and getString return URL
        Context mockContext = mock(Context.class);
        when(mockContext.getString(R.string.gemini_url)).thenReturn("https://fake-gemini-url.com");

        BaseLLM llm = LLMFactory.createLLM(mockContext, "Gemini");

        assertNotNull(llm);
        assertTrue(llm instanceof GeminiLLM);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateUnsupportedLLM_ThrowsException() {
        Context mockContext = mock(Context.class);
        LLMFactory.createLLM(mockContext, "GPT4");
    }
}
