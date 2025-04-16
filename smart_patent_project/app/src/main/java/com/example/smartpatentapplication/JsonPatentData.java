package com.example.smartpatentapplication;

import com.google.gson.annotations.SerializedName;

public class JsonPatentData {

    @SerializedName("Application Number")
    private String applicationNumber;

    @SerializedName("Title")
    private String title;

    @SerializedName("Application Date")
    private String applicationDate;

    @SerializedName("Status")
    private String status;

    @SerializedName("Assignee")
    private String assignee;

    @SerializedName("Publication Date")
    private String publicationDate;

    @SerializedName("Applicant Name")
    private String applicantName;

    // --- Getters ---

    public String getApplicationNumber() {
        return applicationNumber;
    }

    public String getTitle() {
        return title;
    }

    public String getApplicationDate() {
        return applicationDate;
    }

    public String getStatus() {
        return status;
    }

    public String getAssignee() {
        return assignee;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public String getApplicantName() {
        return applicantName;
    }
}
