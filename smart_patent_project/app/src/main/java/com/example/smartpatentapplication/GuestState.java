package com.example.smartpatentapplication;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class GuestState extends UserState{
    public GuestState(UserSession userSession) {
        super(userSession);
    }

    @Override
    public boolean login(String username,String password) {
        UserDAO loader=new UserDAO(userSession.context,username);
        User user=loader.getUser();
        if(user!=null && password.equals(user.getPassword())){
            userSession.user=user;
            if (user.getRole() == UserRole.APPLICANT) {
                UserState nextState = new ApplicationState(user, userSession);
                userSession.setState(nextState);
                return true;
            }
            if (user.getRole() == UserRole.APPROVER) {
                UserState nextState = new ApproverState(user, userSession);
                userSession.setState(nextState);
                return true;
            }
        }
        System.out.println("Login failed!");
        return false;
    }

    @Override
    public boolean request(Patent patent) {
        System.out.println("You need to log in!");
        return false;
    }

    @Override
    public boolean withdraw(Patent patent) {
        return false;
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
        System.out.println("You cannot logout in Guest State!");
        return false;
    }
}
