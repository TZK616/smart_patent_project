package com.example.smartpatentapplication;

import static org.junit.Assert.*;

import android.content.Context;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@RunWith(AndroidJUnit4.class)
public class UserDAOTest {

    private Context context;
    private final String TEST_USERNAME = "meng1@patent.edu";

    @Before
    public void setup() {
        context = ApplicationProvider.getApplicationContext();
    }

    @Test
    public void testGetUserByUsername() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        UserDAO dao = new UserDAO();

        dao.getUserByUsername(TEST_USERNAME, user -> {
            try {
                assertNotNull("User should not be null", user);
                assertEquals("Username mismatch", TEST_USERNAME, user.getUsername());
                assertEquals("User role mismatch", UserRole.APPLICANT, user.getRole());
                assertNotNull("User address should not be null", user.getAddress());
            } finally {
                latch.countDown();
            }
        });

        assertTrue("getUserByUsername timed out", latch.await(10, TimeUnit.SECONDS));
    }

    @Test
    public void testUpdateTreeForUser() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        UserDAO dao = new UserDAO();

        dao.getUserByUsername(TEST_USERNAME, user -> {
            assertNotNull("User should not be null", user);

            dao.updateTree(user, tree -> {
                try {
                    assertNotNull("Returned AVL tree should not be null", tree);
                    List<Patent> patents = tree.inOrder(tree.root);
                    assertNotNull("Patent list should not be null", patents);
                    assertFalse("Patent list should not be empty", patents.isEmpty());

                    assertEquals("smart patent app", tree.root.p.getTitle());
                } finally {
                    latch.countDown();
                }
            });
        });

        assertTrue("updateTree timed out", latch.await(10, TimeUnit.SECONDS));
    }
}
