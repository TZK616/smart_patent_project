package com.example.smartpatentapplication;

public class AuthenticationService {
    /**
     *AuthenticationService serves as a wrapper for user-related data access operations.
     *While Firebase Authentication is used for verifying user credentials,
     *this service provides an additional layer to retrieve user profile data
     *from the database (via UserDAO) after successful authentication.
     */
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
