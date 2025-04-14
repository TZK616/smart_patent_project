package com.example.smartpatentapplication;

import java.util.List;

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
