/**
 * QueryTokenizer.java
 *
 * Author: Zikang Tang (u7873868)
 *
 * This class is responsible for preprocessing and tokenizing raw user queries.
 * It sanitizes the input by removing punctuation and converting to lowercase,
 * then splits the query into individual tokens (words) based on whitespace.
 */
package com.example.smartpatentapplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class QueryTokenizer {

    public String sanitize(String query) {
        return query.replaceAll("[^a-zA-Z0-9\\s\\-]", "").toLowerCase();
    }

    // Split the query statement into a list of tokens
    /**
     * Tokenizes a sanitized query into individual terms by whitespace.
     *
     * @param query The raw or sanitized user input.
     * @return A list of string tokens (words).
     */
    public List<String> tokenize(String query) {
        String sanitized = sanitize(query);
        return Arrays.asList(sanitized.trim().split("\\s+"));
    }
}
