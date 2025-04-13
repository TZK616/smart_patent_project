package com.example.smartpatentapplication;

import java.util.ArrayList;
import java.util.List;
public class SearchFilter {
    private List<Integer> activeYears = new ArrayList<>();

    public SearchFilter() {
    }

    public void setYears(List<Integer> years) {
        this.activeYears = new ArrayList<>(years);
    }

    public List<Integer> getYears() {
        return new ArrayList<>(activeYears); // 避免外部修改原始列表
    }
}
