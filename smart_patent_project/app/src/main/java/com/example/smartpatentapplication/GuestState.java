package com.example.smartpatentapplication;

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
        if(validLogin(username,password)) {
            User user=null;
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

    public boolean validLogin(String inputUsername,String inputPassword){
        try{
            String content=new String(Files.readAllBytes(Paths.get("user_data.json")));
            JSONArray users = new JSONArray(content);
            for (int i=0;i< users.length();i++){
                JSONObject user= users.getJSONObject(i);
                String username=user.getString("username");
                String password=user.getString("password");
                if (inputUsername.equals(username) && inputPassword.equals(password)){
                    return true;
                }
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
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
