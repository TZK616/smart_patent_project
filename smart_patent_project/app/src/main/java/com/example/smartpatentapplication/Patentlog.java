package com.example.smartpatentapplication;

public class Patentlog {

    private String title;
    private String id;
    private PatentStatus status;

    public Patentlog(String title, String id, PatentStatus status) {
        this.title = title;
        this.id = id;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public PatentStatus getStatus() {
        return status;
    }

}
