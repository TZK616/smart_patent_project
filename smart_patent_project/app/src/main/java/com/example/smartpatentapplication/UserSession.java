package com.example.smartpatentapplication;

import android.content.Context;

public class UserSession {
    UserState userState;
    User user;
    Context context;
    private static UserSession instance;
    Patent patent;

    public UserSession(Context context){
        this.context=context;
        UserState defaultState=new GuestState(this);
        setState(defaultState);
    }

    public String getLoggedInUsername() {
        return (user != null) ? user.getUsername() : null;
    }

    public static UserSession getInstance(Context context){
        if (instance==null){
            instance = new UserSession(context);
        }
        return instance;
    }

    public void setState(UserState state){
        this.userState=state;
    }

    public void search(){}
    
    public void login(User user){
        this.user=user;
        UserState newState=UserStateFactory.createUserState(user,this);
        setState(newState);
    }

    public void setUser(User user){
        this.user=user;
    }

    public boolean request(Patent patent){
        return userState.request(patent);
    }
    public boolean withdraw(Patent patent){
        return userState.withdraw(patent);
    }
    public boolean approve(Patent patent){
        return userState.approve(patent);
    }
    public boolean reject(Patent patent){
        return userState.reject(patent);
    }

    public boolean logout(){
        boolean logoutOK=userState.logout();
        if (logoutOK){
            this.user=null;
        }
        return logoutOK;
    }

    public void setPatent(Patent patent) {
        this.patent = patent;
    }

    public Patent getPatent() {
        return patent;
    }

    public void updateUserPatent(Patent p) {
        if (user != null) {
            user.insertPatentToUser(p);
        }
    }


    public void update() {
        if (user == null) return;

        UserDAO dao = new UserDAO();
        dao.updateTree(user, tree -> {
            user.setCaseSeqs(tree);

        });
    }



}
