package com.example.smartpatentapplication;

/**
 * This class represents the behavior of a logged-in user with the role of "Applicant"
 * in the SmartPatentApplication system.
 *
 * This class is part of the State Design Pattern used in {@link UserSession}.
 *
 * Functional Summary:
 * - Allows applicants to request and withdraw patents.
 * - Disallows approving or rejecting patents (returns false for those operations).
 * - On logout, transitions the session back to GuestState.
 *
 * @author: Jingwen Zhang
 */
public class ApplicantState extends UserState{
    User user;
    public ApplicantState(User user, UserSession userSession) {
        super(userSession);
        this.user=user;
    }

    @Override
    public void login(User user) {
        System.out.println("You have logged in!");
    }

    @Override
    public boolean request(Patent patent) {
        return true;
    }

    @Override
    public boolean withdraw(Patent patent) {
        return true;
    }

    @Override
    public boolean approve(Patent patent) {
        return false;
    }

    @Override
    public boolean reject(Patent patent) {
        return false;
    }

    @Override
    public boolean logout() {
        System.out.println("Logout done!");
        UserState nextState=new GuestState(userSession);
        userSession.setState(nextState);
        return true;
    }
}
