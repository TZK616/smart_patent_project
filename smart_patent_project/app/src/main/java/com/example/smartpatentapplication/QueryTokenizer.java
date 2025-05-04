package com.example.smartpatentapplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class QueryTokenizer {
    public String sanitize(String query) {
        return query.replaceAll("[^a-zA-Z0-9\\s\\-]", "").toLowerCase();
    }

    // Split the query statement into a list of tokens
    public List<String> tokenize(String query) {
        String sanitized = sanitize(query);
        return Arrays.asList(sanitized.trim().split("\\s+"));
    }
}
