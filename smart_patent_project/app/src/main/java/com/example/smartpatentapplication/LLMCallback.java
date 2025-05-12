package com.example.smartpatentapplication;

/**
 * Callback interface for handling the asynchronous results of an LLM query.
 *
 * Implementations of this interface receive either a successful response or an error message
 * when interacting with a language model (LLM).
 *
 * @author: Jingwen Zhang
 */
public interface LLMCallback {
    void onSuccess(String response);
    void onError(String errorMessage);
}
