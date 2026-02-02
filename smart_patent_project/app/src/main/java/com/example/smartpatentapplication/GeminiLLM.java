package com.example.smartpatentapplication;

import org.json.*;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/**
 * GeminiLLM is a concrete implementation of the BaseLLM interface that communicates
 * with a Gemini-based large language model API using OkHttp.
 *
 * This class builds and sends a JSON-formatted HTTP POST request to the provided
 * API endpoint, then parses the JSON response to extract generated text.
 *
 * It performs all network operations asynchronously and communicates the results
 * back to the UI through an LLMCallback interface.
 *
 * @author: Jingwen Zhang
 */
public class GeminiLLM implements BaseLLM{
    private String API_URL;
    private OkHttpClient client;

    public GeminiLLM(String url){
       API_URL=url;
       //extend the timeout
       client = new OkHttpClient.Builder().connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
                .readTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
                .writeTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
                .build();
    }

    /**
     * Sends the input question to the Gemini LLM via HTTP POST request and receives
     * the response asynchronously. The result is delivered to the provided callback.
     *
     * @param input    the input prompt or question to send to the LLM
     * @param callback the callback to handle success or error response
     *
     * Note: JSON request formatting, HTTP request configuration, and response parsing logic is based on reference code provided by
     * Bernardo Nunes on Ed Forum and the "Surprise Group Assignment 2025.S1" document.
     */
    @Override
    public void ask(String input, LLMCallback callback) {
        //Define the content type and build the JSON request body
        MediaType mediaType = MediaType.parse("application/json");
        String json = "{\n" +
                "  \"contents\": [\n" +
                "    {\n" +
                "      \"parts\": [\n" +
                "        {\"text\": \"" + input + "\"}\n" +
                "      ]\n" +
                "    }\n" +
                "  ]\n" +
                "}";
        RequestBody body = RequestBody.create(mediaType, json);
        // Construct the HTTP POST request
        Request request = new Request.Builder()
                .url(API_URL)
                .post(body)
                .addHeader("Content-Type", "application/json")
                .build();
        // Enqueue the request for asynchronous execution
        client.newCall(request).enqueue(new Callback() {

            /**
             * Called if the HTTP request fails due to network error or other IO issue.
             */
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onError("Request failed: " + e.getMessage());
            }

            /**
             * Called if the HTTP response is received successfully.
             * Parses the JSON response to extract the generated text.
             */
            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String responseData = response.body().string();
                    try {
                        JSONObject jsonObject = new JSONObject(responseData);
                        JSONArray candidates = jsonObject.getJSONArray("candidates");
                        JSONObject firstCandidate = candidates.getJSONObject(0);
                        JSONObject content = firstCandidate.getJSONObject("content");
                        JSONArray parts = content.getJSONArray("parts");
                        String generatedText = parts.getJSONObject(0).getString("text");
                        callback.onSuccess(generatedText);
                    } catch (JSONException e) {
                        callback.onError("JSON parsing failed: " + e.getMessage());
                    }
                } else {
                    callback.onError("Error code: " + response.code());
                }
            }
        });
    }
}
