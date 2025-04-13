package com.example.smartpatentapplication;

import java.util.List;
public class QueryParser {
    public ParsedQuery parse(List<String> tokens) {
        // 示例逻辑（你可根据需要替换为实际的解析逻辑）
        String keyword = null;
        Integer startYear = null;

        return new ParsedQuery(keyword, startYear);
    }
}

