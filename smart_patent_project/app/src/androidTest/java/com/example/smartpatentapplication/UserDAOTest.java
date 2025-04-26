package com.example.smartpatentapplication;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;
import androidx.test.core.app.ApplicationProvider;

import static org.junit.Assert.*;



@RunWith(AndroidJUnit4.class)
public class UserDAOTest {

    private Context context;
    private UserDAO userDAO;
    private final String TEST_USERNAME = "meng1@patent.edu";

    @Before
    public void setup() {
        context = ApplicationProvider.getApplicationContext();
//        userDAO = new UserDAO(context, TEST_USERNAME);
        userDAO=new UserDAO();
    }

    @Test
    public void testGetUserByUsername(){
        /*Test
     {"username": "comp2100@anu.edu.au",
        "password": "comp2100",
        "role": "applicant",
        "avatar": "profile_pic_caveman",
        "address": "The Australian National University Applicant Canberra ACT 2600 Australia"},
      {"username": "comp6442@anu.edu.au",
        "password": "comp6442",
        "role": "approver",
        "avatar": "profile_pic_caveman",
        "address": "The Australian National University Approver Canberra ACT 2600 Australia"}
    */
        User user1=userDAO.getUserByUsername("comp2100@anu.edu.au");
        assertEquals(user1.getRole(),UserRole.APPLICANT);
        assertEquals(user1.getAddress(),"The Australian National University Applicant Canberra ACT 2600 Australia");
        User user2=userDAO.getUserByUsername("comp6442@anu.edu.au");
        assertEquals(user2.getRole(),UserRole.APPROVER);
        assertEquals(user2.getAddress(),"The Australian National University Approver Canberra ACT 2600 Australia");

    }

    @Test
    public void testLoadSpecificUserFromJson() {
        User u = userDAO.getUser();
        assertNotNull("User should not null", u);
        assertEquals(UserRole.APPLICANT, u.getRole());
        assertEquals(TEST_USERNAME, u.getUsername());
        assertNotNull("Can't get User profile picture", u.getProfilePic());
    }

    @Test
    public void testUpdateTree() {
        User u = userDAO.getUser();
        AVLTree tree = userDAO.updateTree(context, u);
        List<Patent> patents = tree.inOrder(tree.root);

        assertNotNull("Patent should not null", patents);
        assertFalse("Patent should not empty", patents.isEmpty());
        assertEquals("smart patent app", tree.root.p.getTitle());
    }
}




