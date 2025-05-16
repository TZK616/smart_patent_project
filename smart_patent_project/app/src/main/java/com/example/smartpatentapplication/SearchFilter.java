package com.example.smartpatentapplication;

/**
 * SearchFilter.java
 *
 * @Author: Zikang Tang (u7873868)
 *
 * This class defines a simple filter for patent search results,
 * based on approval year. It supports setting a list of active years
 * and checking whether a given patent matches the year constraint.
 */

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
public class SearchFilter {
    private List<Integer> activeYears = new ArrayList<>();

    public SearchFilter() {
    }

    public void setYears(List<Integer> years) {
        this.activeYears = new ArrayList<>(years);
    }

    public List<Integer> getYears() {
        return new ArrayList<>(activeYears); // Avoid external modifications to the original list
    }

    public boolean matches(Patent patent) {
        if (activeYears.isEmpty()) return true;

        Date approveDate = patent.getApproveDate();
        if (approveDate == null) return false;

        Calendar cal = Calendar.getInstance();
        cal.setTime(approveDate);
        int year = cal.get(Calendar.YEAR);

        return activeYears.contains(year);
    }
}
