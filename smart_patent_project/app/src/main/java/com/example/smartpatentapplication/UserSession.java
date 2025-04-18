package com.example.smartpatentapplication;

import android.content.Context;

public class UserSession {
    UserState userState;
    User user;
    Context context;

    public UserSession(Context context){
        this.context=context;
        UserState defaultState=new GuestState(this);
        setState(defaultState);
    }

    public void setState(UserState state){
        this.userState=state;
    }

    public void search(){}
    
    public boolean login(String username,String password){
       UserState newState=UserStateFactory.createUserState(user,this);
       setState(newState);
       boolean loginOk = newState.login(username,password);
       if (loginOk) {
            this.user = user;
       }
       return loginOk;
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


}
