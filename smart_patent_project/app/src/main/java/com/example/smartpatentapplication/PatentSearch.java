package com.example.smartpatentapplication;

import android.content.Context;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class PatentSearch {
    private FirebaseService firebase;
    private List<String> knownKeywords;
    private InvertedIndexAVLTree indexTree;
    private QueryTokenizer tokenizer = new QueryTokenizer();


    //private final Map<String, Patent> patentDatabase;

//    public PatentSearch(InvertedIndexAVLTree indexTree, Map<String, Patent> patentDatabase) {
//        this.indexTree = indexTree;
//        this.patentDatabase = patentDatabase;
//    }
    public PatentSearch(InvertedIndexAVLTree indexTree){
        this.indexTree = indexTree;
    }

//    public PatentSearch(FirebaseService firebase) {
//        this.firebase = firebase;
//        this.knownKeywords = new ArrayList<>();
//    }

//    public List<Patent> search(ParsedQuery query, SearchFilter filter, String sort) {
//        Map<String, Integer> patentFrequency = new HashMap<>();
//
//        // Collect the patentids that match the keywords and calculate the occurrence frequency
//        for (String kw : query.getKeyword()) {
//            Set<String> ids = indexTree.search(kw);
//            for (String id : ids) {
//                patentFrequency.put(id, patentFrequency.getOrDefault(id, 0) + 1);
//            }
//        }
//
//        // Construct the maximum heap and sort by frequency (default by relevance)
//        PriorityQueue<Map.Entry<String, Integer>> pq = new PriorityQueue<>(
//                (a, b) -> b.getValue() - a.getValue()
//        );
//        pq.addAll(patentFrequency.entrySet());
//
//        List<Patent> results = new ArrayList<>();
//        Calendar cal = Calendar.getInstance();
//
//        // Traverse the sorted patentIDs and filter out the valid items
//        while (!pq.isEmpty()) {
//            String patentId = pq.poll().getKey();
//            Patent patent = getPatentById(patentId);
//
//            if (patent == null || patent.getApproveDate() == null) continue;
//
//            cal.setTime(patent.getApproveDate());
//            int approveYear = cal.get(Calendar.YEAR);
//
//            boolean inYearRange =
//                    (query.getStartYear() == null || approveYear >= query.getStartYear()) &&
//                            (query.getEndYear() == null || approveYear <= query.getEndYear());
//
//            if (inYearRange && filter.matches(patent)) {
//                results.add(patent);
//            }
//        }
//
//        // 4. sort by choosen way
//        if ("bytime".equalsIgnoreCase(sort)) {
//            results.sort((a, b) -> b.getApproveDate().compareTo(a.getApproveDate())); // time dsc
//        }
//
//        return results;
//    }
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

//    private Patent getPatentById(String id) {
//        return patentDatabase.get(id);
//    }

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
