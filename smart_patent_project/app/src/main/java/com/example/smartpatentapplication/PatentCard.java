package com.example.smartpatentapplication;

public class PatentCard {
    private String title;
    private String id;
    private String applier;

    public PatentCard(String title, String id, String applier) {
        this.title = title;
        this.id = id;
        this.applier = applier;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public String getApplier() {
        return applier;
    }
}

