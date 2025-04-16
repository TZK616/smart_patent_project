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


    private final Map<String, Patent> patentDatabase;

    public PatentSearch(InvertedIndexAVLTree indexTree, Map<String, Patent> patentDatabase) {
        this.indexTree = indexTree;
        this.patentDatabase = patentDatabase;
    }

//    public PatentSearch(FirebaseService firebase) {
//        this.firebase = firebase;
//        this.knownKeywords = new ArrayList<>(); // 或者从 Firebase 加载关键词
//    }

    public List<Patent> search(ParsedQuery query, SearchFilter filter, String sort) {
        Map<String, Integer> patentFrequency = new HashMap<>();

        // 1. 收集关键词匹配的 patentID 并统计出现频率
        for (String kw : query.getKeyword()) {
            Set<String> ids = indexTree.search(kw);
            for (String id : ids) {
                patentFrequency.put(id, patentFrequency.getOrDefault(id, 0) + 1);
            }
        }

        // 2. 构造最大堆按频率排序（默认按相关性）
        PriorityQueue<Map.Entry<String, Integer>> pq = new PriorityQueue<>(
                (a, b) -> b.getValue() - a.getValue()
        );
        pq.addAll(patentFrequency.entrySet());

        List<Patent> results = new ArrayList<>();
        Calendar cal = Calendar.getInstance();

        // 3. 遍历已排序的 patentIDs，筛选有效项
        while (!pq.isEmpty()) {
            String patentId = pq.poll().getKey();
            Patent patent = getPatentById(patentId);

            if (patent == null || patent.getApproveDate() == null) continue;

            cal.setTime(patent.getApproveDate());
            int approveYear = cal.get(Calendar.YEAR);

            boolean inYearRange =
                    (query.getStartYear() == null || approveYear >= query.getStartYear()) &&
                            (query.getEndYear() == null || approveYear <= query.getEndYear());

            if (inYearRange && filter.matches(patent)) {
                results.add(patent);
            }
        }

        // 4. sort by choosen way
        if ("bytime".equalsIgnoreCase(sort)) {
            results.sort((a, b) -> b.getApproveDate().compareTo(a.getApproveDate())); // time des
        }

        return results;
    }

    private Patent getPatentById(String id) {
        return patentDatabase.get(id);
    }

    public List<String> suggestCorrections(String query) {
        // 返回拼写建议
        return new ArrayList<>();
    }

    public List<String> findSimilarTokens(String input) {
        // 返回相似词
        return new ArrayList<>();
    }
}
