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



@RunWith(AndroidJUnit4.class)
public class UserDAOTest {

    private Context context;
    private UserDAO userDAO;

    @Before
    public void setup() {
        context = ApplicationProvider.getApplicationContext();
        userDAO = new UserDAO(context);
    }

    @Test
    public void testLoadUsersFromJson() {
        User u = userDAO.getUserByUsername("meng1@patent.edu");
        assertNotNull(u);
        assertEquals(UserRole.APPLICANT, u.getRole());
        assertEquals("meng1@patent.edu", u.getUsername());
        assertNotNull(u.getProfilePic());
    }


    @Test
    public void testUpdateTree() {
        User u = userDAO.getUserByUsername("meng1@patent.edu");
        AVLTree tree = userDAO.updateTree(context, u);
        List<Patent> patents = tree.inOrder(tree.root);
        assertNotNull(patents);
        assertTrue(patents.size() > 0);
        assertEquals(tree.root.p.getTitle(), "smart patent app");

    }


}
