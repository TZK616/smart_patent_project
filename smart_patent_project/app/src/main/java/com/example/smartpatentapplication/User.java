package com.example.smartpatentapplication;

import android.content.Context;
import android.graphics.Bitmap;


/***
 * This class stores a user's data and information
 * @author Tilun Meng
 * @version 1.0
 * @since 12 Apr
 */
public class User {
    String username;
    UserRole role;
    String address;
    Bitmap profilePic;
    AVLTree caseSeqs;
    String password;

    public User() {}
    public User(String applicant, UserRole userRole) {
        this.username = applicant;
        this.role = userRole;
    }

    public String getUsername() {
        return username;
    }
    public  String getPassword(){ return password ; }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserRole getRole() {
        return role;
    }
    public void setRole(UserRole role) {
        this.role = role;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public Bitmap getProfilePic() {
        return profilePic;
    }
    public void setProfilePic(Bitmap profilePic) {
        this.profilePic = profilePic;
    }

    public AVLTree getCaseSeqs() {
        return caseSeqs;
    }
    public void setCaseSeqs(AVLTree caseSeqs) {
        this.caseSeqs = caseSeqs;
    }

    public void insertPatentToUser(Patent patent){
        if (caseSeqs == null) {
            caseSeqs = new AVLTree();
        }
        caseSeqs.root =  caseSeqs.insert(caseSeqs.root,patent);
    }

    public boolean equals(User u2) {
        if (this.role != u2.role){
            return false ;
        }
        if (u2 == null || u2.username == null || this.username == null) {
            return false;
        } else {
            return this.username.equals(u2.username);
        }
    }
}
