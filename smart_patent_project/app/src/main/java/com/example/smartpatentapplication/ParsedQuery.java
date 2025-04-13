package com.example.smartpatentapplication;

public class ParsedQuery {
    private String keyword;
    private Integer startYear;

    public ParsedQuery() {
    }

    public ParsedQuery(String keyword, Integer startYear) {
        this.keyword = keyword;
        this.startYear = startYear;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public Integer getStartYear() {
        return startYear;
    }

    public void setStartYear(Integer startYear) {
        this.startYear = startYear;
    }

    @Override
    public String toString() {
        return "ParsedQuery{" +
                "keyword='" + keyword + '\'' +
                ", startYear=" + startYear +
                '}';
    }
}
