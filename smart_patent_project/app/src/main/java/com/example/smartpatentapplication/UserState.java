package com.example.smartpatentapplication;

public abstract class UserState {
    protected UserSession userSession;

    public UserState(UserSession userSession){
        this.userSession=userSession;
    }

    public void search(){}
    public abstract boolean login(String username,String password);
    public abstract boolean request(Patent patent);
    public abstract boolean withdraw(Patent patent);
    public abstract boolean approve(Patent patent);
    public abstract boolean reject(Patent patent);
    public abstract boolean logout();
}

