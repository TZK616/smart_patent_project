package com.example.smartpatentapplication;

public interface BaseLLM {
    public abstract void ask(String input, LLMCallback callback);
}
