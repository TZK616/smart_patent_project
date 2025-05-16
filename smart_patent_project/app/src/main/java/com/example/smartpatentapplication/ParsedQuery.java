package com.example.smartpatentapplication;

import java.util.List;
/**
 * ParsedQuery.java
 *
 * @Author: Zikang Tang (u7873868)
 *
 * This class represents a structured query parsed from a user's input string.
 * It contains a list of keywords to search, and optional year range filters (startYear, endYear).
 * The class is used as a data model for query processing in the smart patent search system.
 */
public class ParsedQuery {
    private List<String> keyword;
    private Integer startYear;
    private Integer endYear;

    public ParsedQuery() {
    }

    public ParsedQuery(List<String> keyword, Integer startYear, Integer endYear) {
        this.keyword = keyword;
        this.startYear = startYear;
        this.endYear = endYear;
    }

    public List<String> getKeyword() {
        return keyword;
    }

    public void setKeyword(List<String> keyword) {
        this.keyword = keyword;
    }

    public Integer getStartYear() {
        return startYear;
    }

    public void setStartYear(Integer startYear) {
        this.startYear = startYear;
    }

    public Integer getEndYear() {
        return endYear;
    }

    public void setEndYear(Integer endYear) {
        this.endYear = endYear;
    }

    @Override
    public String toString() {
        return "ParsedQuery{" +
                "keyword='" + keyword + '\'' +
                ", startYear=" + startYear +
                ", endYear=" + endYear +
                '}';
    }
}
