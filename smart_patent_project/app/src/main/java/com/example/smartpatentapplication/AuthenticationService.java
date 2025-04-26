package com.example.smartpatentapplication;

public class AuthenticationService {
    private UserDAO userDAO;
    public AuthenticationService(){
        userDAO=new UserDAO();
    }

    public void authenticate(String username, AuthenticationCallback callback){
        userDAO.getUserByUsername(username, new UserDAO.UserCallback() {
            @Override
            public void onUserRetrieved(User user) {
                callback.onAuthenticated(user);
            }
        });
    }

    public interface AuthenticationCallback {
        void onAuthenticated(User user);
    }
}
