package com.example.smartpatentapplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class QueryParser {
    private static final Set<String> STOP_WORDS = new HashSet<>(Arrays.asList(
            "the", "a", "an", "of", "in", "on", "at", "by", "for", "and", "or", "but", "to", "with", "from"
    ));
    public ParsedQuery parse(List<String> tokens) {
        // 示例逻辑（你可根据需要替换为实际的解析逻辑）
        List<String> keywords = new ArrayList<>();
        Integer startYear = null;
        Integer endYear = null;

        for(String token : tokens){
            String lower = token.toLowerCase();
            if(lower.matches("\\d{4}")){
                int year = Integer.parseInt(lower);
                if(startYear == null || year < startYear){
                    startYear = year;
                }
                if(endYear == null || endYear < year){
                    endYear = year;
                }
            }
            else if (lower.matches("\\d{4}-\\d{4}")) {
                String[] years = lower.split("-");
                int y1 = Integer.parseInt(years[0]);
                int y2 = Integer.parseInt(years[1]);
                startYear = Math.min(y1, y2);
                endYear = Math.max(y1, y2);
            }
            else {
                if(!STOP_WORDS.contains(lower)) {
                    keywords.add(lower);
                }
            }
        }

        return new ParsedQuery(keywords, startYear, endYear);
    }
}

