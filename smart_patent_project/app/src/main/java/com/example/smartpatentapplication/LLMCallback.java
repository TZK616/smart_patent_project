package com.example.smartpatentapplication;

public interface LLMCallback {
    void onSuccess(String response);
    void onError(String errorMessage);
}
