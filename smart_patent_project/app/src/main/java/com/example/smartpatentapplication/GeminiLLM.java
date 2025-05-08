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

    @Override
    public void ask(String input, LLMCallback callback) {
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
        Request request = new Request.Builder()
                .url(API_URL)
                .post(body)
                .addHeader("Content-Type", "application/json")
                .build();
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onError("Request failed: " + e.getMessage());
            }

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
