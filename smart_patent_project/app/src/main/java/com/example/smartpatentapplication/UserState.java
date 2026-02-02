package com.example.smartpatentapplication;

/**
 * Abstract base class for representing different user states in the SmartPatentApplication.
 *
 * Implements the State Design Pattern to control available actions
 * (e.g., login, request, approve) based on user role (Guest, Applicant, Approver).
 *
 * Subclasses must implement behaviors for each action depending on the user's state.
 *
 * @author Jingwen Zhang
 */
public abstract class UserState {
    protected UserSession userSession;

    public UserState(UserSession userSession){
        this.userSession=userSession;
    }

    public abstract void login(User user);
    public abstract boolean request(Patent patent);
    public abstract boolean withdraw(Patent patent);
    public abstract boolean approve(Patent patent);
    public abstract boolean reject(Patent patent);
    public abstract boolean logout();
}

