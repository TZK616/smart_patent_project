package com.example.smartpatentapplication;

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
