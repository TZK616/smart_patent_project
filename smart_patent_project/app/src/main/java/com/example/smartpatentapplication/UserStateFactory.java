package com.example.smartpatentapplication;

/**
 * Factory class for creating the appropriate UserState
 * based on the user's role (e.g. Applicant, Approver, Guest).
 *
 * This supports the State Design Pattern used in {@link UserSession}.
 *
 * @author Jingwen Zhang
 */
public class UserStateFactory {
    public static UserState createUserState(User user,UserSession userSession){
        if (user==null||user.getRole() == null){
            return new GuestState(userSession);
        }
        switch (user.getRole()){
            case APPLICANT:
                return new ApplicantState(user,userSession);
            case APPROVER:
                return new ApproverState(user,userSession);
            default:
                return new GuestState(userSession);
        }
    }
}
