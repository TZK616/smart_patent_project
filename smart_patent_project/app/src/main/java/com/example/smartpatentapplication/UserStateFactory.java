package com.example.smartpatentapplication;

public class UserStateFactory {
    public static UserState createUserState(User user,UserSession userSession){
        if (user==null||user.getRole() == null){
            return new GuestState(userSession);
        }
        switch (user.getRole()){
            case APPLICANT:
                return new ApplicationState(user,userSession);
            case APPROVER:
                return new ApproverState(user,userSession);
            default:
                return new GuestState(userSession);
        }
    }
}
