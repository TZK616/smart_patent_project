package com.example.smartpatentapplication;

import android.content.Context;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
/**
 * PatentSearch.java
 *
 * Author: Zikang Tang (u7873868)
 *
 * This class handles keyword-based search and token correction in a patent retrieval system.
 * It leverages an InvertedIndexAVLTree to support efficient search of patents by keywords,
 * provides similarity correction via Levenshtein distance, and supports frequency-based ranking.
 */
public class PatentSearch {
    private FirebaseService firebase;
    private List<String> knownKeywords;
    private InvertedIndexAVLTree indexTree;
    private QueryTokenizer tokenizer = new QueryTokenizer();

    public PatentSearch(InvertedIndexAVLTree indexTree){
        this.indexTree = indexTree;
    }


    /**
     * Searches for patent IDs based on a parsed query.
     * Keyword matches are ranked by frequency (number of matching keywords).
     *
     * @param query  A ParsedQuery object containing keywords and optional year filters.
     * @param filter A SearchFilter object (currently unused but extendable).
     * @param sort   Sort method ("time" or "relevance", currently not used here).
     *
     * @return A list of patent IDs sorted by relevance (match frequency).
     */
    public List<String> searchForIds(ParsedQuery query, SearchFilter filter, String sort){
        Map<String,Integer> patentFrequency = new HashMap<>();
        for(String kw : query.getKeyword()){
            Set<String> ids = indexTree.search(kw);
            for(String id : ids){
                patentFrequency.put(id, patentFrequency.getOrDefault(id, 0) + 1);
            }
        }
        PriorityQueue<Map.Entry<String, Integer>> pq = new PriorityQueue<>(
                (a, b) -> b.getValue() - a.getValue()
        );
        pq.addAll(patentFrequency.entrySet());

        List<String> sortedIds = new ArrayList<>();
        while(!pq.isEmpty()){
            sortedIds.add(pq.poll().getKey());
        }
        return sortedIds;

    }


    /**
     * Suggests corrections for tokens in the input query based on Levenshtein similarity.
     *
     * @param query  Raw user query string.
     *
     * @return A list of corrected (closest) tokens.
     */
    public List<String> suggestCorrections(String query) {
        // Return spelling suggestions
        List<String> suggestions = new ArrayList<>();
        List<String> tokens = tokenizer.tokenize(query);
        for (String token : tokens) {
            String suggestion = findClosestToken(token);
            if (suggestion != null) suggestions.add(suggestion);
        }
        return suggestions;
    }

    /**
     * Finds similar (corrected) tokens for a list of input tokens.
     *
     * @param inputtokens  List of tokens to correct.
     * @return A list of closest valid tokens.
     */
    public List<String> findSimilarTokens(List<String> inputtokens) {
        // Return similar words
        List<String> result = new ArrayList<>();
        for(String token : inputtokens){
            String suggestion = findClosestToken(token);
            if(suggestion != null){
                result.add(suggestion);
            }
        }
        return new ArrayList<>();
    }
    /**
     * Finds the closest known token to a given input based on Levenshtein distance.
     *
     * @param token  Input token to correct.
     * @return Closest known token if within distance ≤ 2; otherwise null.
     */
    private String findClosestToken(String token){
        String bestMatch = null;
        int minDistance = Integer.MAX_VALUE;

        for (String known : indexTree.getAllKeywords()) {
            int dist = levenshteinDistance(token.toLowerCase(), known.toLowerCase());
            if (dist < minDistance && dist <= 2) {
                minDistance = dist;
                bestMatch = known;
            }
        }

        return bestMatch;
    }

    /**
     * Calculates Levenshtein edit distance between two strings.
     * Used for token similarity comparison.
     *
     * @param a First string
     * @param b Second string
     * @return Minimum number of edits (insertions, deletions, substitutions) to convert a → b
     */
    public int levenshteinDistance(String a , String b){
        int[][] dp = new int[a.length()+1][b.length()+1];
        for(int i =0; i <= a.length(); i++){
            dp[i][0] = i;
        }
        for(int j =0; j <= b.length(); j++){
            dp[0][j] = j;
        }
        for(int i =1;i <= a.length(); i++){
            for(int j = 1; j <= b.length(); j++){
                if(a.charAt(i-1) == b.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1];
                }
                else{
                    dp[i][j] = 1 + Math.min(dp[i-1][j-1],Math.min(dp[i-1][j],dp[i][j-1]));
                }
            }
        }
        return dp[a.length()][b.length()];
    }
}
