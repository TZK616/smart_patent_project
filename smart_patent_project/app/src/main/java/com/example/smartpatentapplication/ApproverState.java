package com.example.smartpatentapplication;

/**
 * This class represents the behavior of a logged-in user with the role of "Approver"
 * in the SmartPatentApplication system.
 *
 * This class is part of the State Design Pattern used in {@link UserSession}.
 *
 * Functional Summary:
 * - Allows Approver to approve and reject patents.
 * - Disallows requesting or withdrawing patents (returns false for those operations).
 * - On logout, transitions the session back to GuestState.
 *
 * @author: Jingwen Zhang
 */
public class ApproverState extends UserState{
    User user;
    public ApproverState(User user,UserSession userSession) {
        super(userSession);
        this.user=user;
    }

    @Override
    public void login(User user) {
        System.out.println("You have logged in!");
    }

    @Override
    public boolean request(Patent patent) {
        System.out.println("You cannot do this!");
        return false;
    }

    @Override
    public boolean withdraw(Patent patent) {
        return false;
    }

    @Override
    public boolean approve(Patent patent) {
        return true;
    }

    @Override
    public boolean reject(Patent patent) {
        return true;
    }

    @Override
    public boolean logout() {
        System.out.println("Logout done!");
        UserState nextState=new GuestState(userSession);
        userSession.setState(nextState);
        return true;
    }
}
