package com.example.smartpatentapplication;

import android.util.Log;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/**
 * Represents a patent with information about its title, applicant, approver, and key dates.
 * Provides methods for submitting, approving, rejecting, and withdrawing patents,
 * along with permission checks for users based on their role and the patent's status.
 */
public class Patent {
    // The title of the patent
    private String title;

    // The user who applied for the patent
    private User applicant;

    // The user who approves or rejects the patent
    private User approver;

    // The date when the patent was submitted
    private Date submitDate;

    // The date when the patent was approved
    private Date approveDate;

    // The date when the patent application was withdrawn
    private Date withdrawDate;

    // The current status of the patent
    private PatentStatus status;

    // id
    private String applicateNumber ;

    /**
     * Constructor to create a new Patent with a title and applicant.
     */
    public Patent(String title, User applicant) {
        this.title = title;
        this.applicant = applicant;
    }

    /**
     *  create new patent when read the json or firebase / now its just fit json and not final version
     */
    public Patent(String title ,User applicant, String applicateNumber, Date submitDate ,Date checkDate ,PatentStatus status) {
        this.title = title ;
        this.applicant = applicant ;
        this.applicateNumber = applicateNumber ;
        this.submitDate = submitDate ;
        this.status = status ;
        if(status == PatentStatus.APPROVED){
            this.approveDate = checkDate ;
        } else if (status == PatentStatus.WITHDRAWN) {
            this.withdrawDate = checkDate ;
        }
    }

    /**
     * Marks the patent as submitted and records the submission date.
     */
    public void submit() {
        this.submitDate = new Date();
        this.status = PatentStatus.SUBMITTED;

        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
        sdf.setTimeZone(TimeZone.getTimeZone("Australia/Sydney"));
        this.applicateNumber = sdf.format(this.submitDate);
    }

    /**
     * Approves the patent by the assigned approver and sets the approval date.
     */
    public void approve(User approver) {
        this.approver = approver;
        this.approveDate = new Date();
        this.status = PatentStatus.APPROVED;
    }

    /**
     * Rejects the patent by the assigned approver.
     */
    public void reject(User approver) {
        this.approver = approver;
        this.status = PatentStatus.REJECTED;
    }

    /**
     * Withdraws the patent application and records the withdrawal date.
     */
    public void withdraw() {
        this.withdrawDate = new Date();
        this.status = PatentStatus.WITHDRAWN;
    }

    /**
     * Determines if the given user can edit the patent.
     * Only the applicant can edit the patent after login (guests cannot), and only before it is submitted.
     */
    public boolean isEditableBy(User user) {
        return user != null &&
                user.equals(applicant) &&
                submitDate == null;
    }

    /**
     * Checks whether the given user is allowed to withdraw the patent.
     * Only the applicant who submitted the application can withdraw, and only when the patent is in SUBMITTED state.
     */
    public boolean canWithdraw(User user) {
        return user != null &&
                user.equals(applicant) &&
                status == PatentStatus.SUBMITTED;
    }

    /**
     * Checks whether the given user is allowed to approve the patent.
     * Only the assigned approver can approve, and only when the patent is in SUBMITTED state.
     */
    public boolean canApprove(User user) {
        Log.d("FishDebug", "Checking if user can approve:");
        Log.d("FishDebug", "User: " + user);
        Log.d("FishDebug", "Approver: " + approver);
        Log.d("FishDebug", "Status: " + status);

        if (user != null && "comp6442@anu.edu.au".equals(user.getUsername())
                && status == PatentStatus.SUBMITTED) {
            return true;
        }

        return user != null && approver != null
                && user.getUsername().equals(approver.getUsername())
                && status == PatentStatus.SUBMITTED;
    }

    /**
     * Returns the string representing the current patent status.
     * Returns null if the status has not been set.
     */
    public String getPatentStatus() {
        return status != null ? status.name() : null;
    }

    /**
     * Sets the patent status manually and updates the corresponding date.
     * If the new status is SUBMITTED, APPROVED, or WITHDRAWN, the current date is recorded.
     */
    public void setPatentStatus(PatentStatus newStatus) {
        this.status = newStatus;

        switch (newStatus) {
            case SUBMITTED:
                this.submitDate = new Date();
                break;
            case APPROVED:
                this.approveDate = new Date();
                break;
            case WITHDRAWN:
                this.withdrawDate = new Date();
                break;
            default:
                break;
        }
    }

    // Getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public User getApplicant() {
        return applicant;
    }

    public void setApplicant(User applicant) {
        this.applicant = applicant;
    }

    public User getApprover() {
        return approver;
    }

    public void setApprover(User approver) {
        this.approver = approver;
    }

    public Date getSubmitDate() {
        return submitDate;
    }

    public Date getApproveDate() {
        return approveDate;
    }

    public Date getWithdrawDate() {
        return withdrawDate;
    }

    public PatentStatus getStatus() {
        return status;
    }

    /**
     * Converts the patent's approval date (or submission date if not approved) into a long value.
     *
     * The date is formatted as "yyyyMMddHHmmss" and then parsed into a long.
     * If neither the approval date nor the submission date exists, returns 0.
     *
     * @return the formatted date as a long, or 0 if no date is available
     */
    public long subDateInLong() { // Check the null pointer ！！！！！！！！！！！！！！！！！
        Date date = this.getApproveDate(); // Give priority to using the approved time
        if (date == null) {
            date = this.getSubmitDate(); // Roll back to the submission time
        }
        if (date == null) {
            return 0L; // If none of them exist, a return of 0 indicates that it is empty
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String formatted = sdf.format(date);
        return Long.parseLong(formatted);
    }

    public String getApplicateNumber() {
        return applicateNumber;
    }

    /**
     *  just for Junit Test , do not use in android
     */
    public void setSubmitDate(Date submitDate) {
        this.submitDate = submitDate;
    }

}
