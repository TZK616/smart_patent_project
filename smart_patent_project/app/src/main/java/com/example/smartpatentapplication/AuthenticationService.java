package com.example.smartpatentapplication;

public class AuthenticationService {
    private UserDAO userDAO;
    public AuthenticationService(){
        userDAO=new UserDAO();
    }

    public User authenticate(String username){
        return userDAO.getUserByUsername(username);
    }
}
