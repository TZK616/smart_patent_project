package com.example.smartpatentapplication;

public class ApproverState extends UserState{
    User user;
    public ApproverState(User user,UserSession userSession) {
        super(userSession);
        this.user=user;
    }

    @Override
    public boolean login(String username,String password) {
        System.out.println("You have logged in!");
        return false;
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
