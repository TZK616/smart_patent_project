package com.example.smartpatentapplication;

import android.content.Context;

public class LLMFactory {
    /**
     * Creates an instance of an LLM integration based on the given type.
     * @param context the application or activity context
     * @param type the desired LLM type
     * @return an instance of the corresponding {@link BaseLLM} implementation
     * @throws IllegalArgumentException if the given type is unsupported
     */
    public static BaseLLM createLLM(Context context,String type){
        if (type.equalsIgnoreCase("Gemini")){
            String url=context.getString(R.string.gemini_url);
            return new GeminiLLM(url);
        }
        // can add future LLM support here
        else {
            throw new IllegalArgumentException("Unsupported LLM type: " + type);
        }
    }
}
