package com.example.smartpatentapplication;

/**
 * Interface for integrating a Large Language Model (LLM) into the app.
 * Allows sending input and receiving a response via callback.
 *
 * @author: Jingwen Zhang
 */
public interface BaseLLM {
    public abstract void ask(String input, LLMCallback callback);
}
