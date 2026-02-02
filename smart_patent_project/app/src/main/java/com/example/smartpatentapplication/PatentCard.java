package com.example.smartpatentapplication;

/**
 * PatentCard.java
 *
 * This class prepares information for each patent in search service
 * @Author: Hannah Hu, Zikang Tang
 */

import java.util.Date;

public class PatentCard {
    private String title;
    private String id;
    private String applier;

    private Date approveDate;

    public Date getApproveDate() {
        return approveDate;
    }

    public void setApproveDate(Date approveDate) {
        this.approveDate = approveDate;
    }

    public PatentCard(String title, String id, String applier, Date approveDate) {
        this.title = title;
        this.id = id;
        this.applier = applier;
        this.approveDate = approveDate;
    }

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

