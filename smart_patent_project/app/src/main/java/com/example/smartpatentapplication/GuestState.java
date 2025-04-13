package com.example.smartpatentapplication;

public class GuestState extends UserState{
    public GuestState(UserSession userSession) {
        super(userSession);
    }

    @Override
    public boolean search() {
        return true;
    }

    @Override
    public boolean login(User user) {
        if (user.getRole()==UserRole.APPLICANT){
            UserState nextState=new ApplicationState(user,userSession);
            userSession.setState(nextState);
            return true;
        }
        if (user.getRole()==UserRole.APPROVER){
            UserState nextState=new ApproverState(user,userSession);
            userSession.setState(nextState);
            return true;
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
