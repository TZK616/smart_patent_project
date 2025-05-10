package com.example.smartpatentapplication;

public class UserStateFactory {
    /**
     *  Creates a {@link UserState} instance based on the given user's role.
     *  If the user is null or has no defined role, a {@link GuestState} is returned by default.
     * @param user the authenticated user (can be null)
     * @param userSession the current user session
     * @return a corresponding {@link UserState} instance such as {@link ApplicantState},{@link ApproverState}, or {@link GuestState}
     */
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
