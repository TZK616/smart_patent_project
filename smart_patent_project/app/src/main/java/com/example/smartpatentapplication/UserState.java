package com.example.smartpatentapplication;

public abstract class UserState {
    protected UserSession userSession;

    public UserState(UserSession userSession){
        this.userSession=userSession;
    }

    public abstract boolean search();
    public abstract boolean login(User user);
    public abstract boolean request(Patent patent);
    public abstract boolean withdraw(Patent patent);
    public abstract boolean approve(Patent patent);
    public abstract boolean reject(Patent patent);
    public abstract boolean logout();
}

