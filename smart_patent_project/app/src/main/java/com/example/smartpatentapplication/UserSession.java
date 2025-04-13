package com.example.smartpatentapplication;

public class UserSession {
    UserState userState;
    User user;

    public UserSession(){
        UserState defaultState=new GuestState(this);
        setState(defaultState);
    }

    public void setState(UserState state){
        this.userState=state;
    }

    public boolean search(){
        return userState.search();
    }
    public boolean login(User user){
       UserState newState=UserStateFactory.createUserState(user,this);
       setState(newState);
       boolean loginOk = newState.login(user);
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
