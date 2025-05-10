package com.example.smartpatentapplication;

import android.content.Context;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class UserSession {
    UserState userState;
    User user;
    Context context;
    private static UserSession instance;
    Patent patent;

    List<Patent> PElist ;

    public UserSession(Context context){
        this.context=context;
        UserState defaultState=new GuestState(this);
        setState(defaultState);
        this.PElist = new ArrayList<>();
    }

    public static synchronized UserSession getInstance(Context ctx) {
        if (instance == null) instance = new UserSession(ctx);
        return instance;
    }

    public String getLoggedInUsername() {
        return (user != null) ? user.getUsername() : null;
    }

//    public static UserSession getInstance(Context context){
//        if (instance==null){
//            instance = new UserSession(context);
//        }
//        return instance;
//    }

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
        }else {
            Log.d("ApplicantPatentLog", "__NULL__: " );
        }
    }


    public void update() {
        if (user == null) return;

        UserDAO dao = new UserDAO();
        dao.updateTree(user, tree -> {
            user.setCaseSeqs(tree);

        });
    }

    public void update(Runnable onUpdated) {
        if (user == null) return;

        UserDAO dao = new UserDAO();
        dao.updateTree(user, tree -> {
            user.setCaseSeqs(tree);
            if (onUpdated != null) {
                onUpdated.run();
            }
        });
    }

    public void setPElist(List<Patent> PElist) {
        this.PElist = PElist;
    }

    public List<Patent> getPElist() {
        return PElist;
    }
    public void addPatent(Patent p){
        PElist.add(p) ;
    }



}
