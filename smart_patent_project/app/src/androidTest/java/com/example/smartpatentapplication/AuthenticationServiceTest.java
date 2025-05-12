package com.example.smartpatentapplication;

import static org.junit.Assert.assertNotNull;


import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Unit test for AuthenticationService using a real Firestore user document.
 *
 * Verifies that user data is correctly retrieved and mapped into a User object
 * via the authenticate() method using a callback.
 *
 * Uses CountDownLatch to handle asynchronous operations in a blocking test flow.
 *
 * @author Jingwen Zhang
 */
public class AuthenticationServiceTest {
    private AuthenticationService authService;

    @Before
    public void setUp(){
        authService = new AuthenticationService();
    }

    @Test
    public void testAuthenticate_userDataFromFirestore() throws InterruptedException {
        String testUsername = "comp2100@anu.edu.au"; // test example

        CountDownLatch latch = new CountDownLatch(1);
        AtomicReference<User> userRef = new AtomicReference<>();
        AtomicReference<Throwable> errorRef = new AtomicReference<>();

        authService.authenticate(testUsername, user -> {
            try {
                userRef.set(user);
            } catch (Throwable e) {
                errorRef.set(e);
            } finally {
                latch.countDown();
            }
        });

        boolean completed = latch.await(5, TimeUnit.SECONDS);
        assertTrue("Timeout while waiting for authentication callback", completed);

        if (errorRef.get() != null) {
            throw new AssertionError(errorRef.get());
        }

        User user = userRef.get();
        assertNotNull("User should not be null", user);
        assertEquals("comp2100@anu.edu.au", user.getUsername());
        assertEquals("comp2100", user.getPassword());
        assertEquals("applicant", user.getRole().toString().toLowerCase());
        assertEquals("The Australian National University Applicant Canberra ACT 2600 Australia", user.getAddress());
    }


}


