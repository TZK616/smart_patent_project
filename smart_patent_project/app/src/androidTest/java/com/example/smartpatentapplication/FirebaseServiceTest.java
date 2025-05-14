package com.example.smartpatentapplication;

/**
 * Tests firebase connection.
 *
 * @author Wenyu Dai
 */

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import android.util.Log;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public class FirebaseServiceTest {
    FirebaseService firebaseService;
    FirebaseFirestore db;

    @Before
    public void initConnection() {
        firebaseService = FirebaseService.getInstance();
        db = firebaseService.getDb();
    }

    @Test
    public void testGetUserByEmail() throws InterruptedException {
        assertNotNull("Firestore db instance should not be null", db);
        Log.d("testGetUserByEmail(): ", "db connection is created");

        String testEmail = "comp2100@anu.edu.au";
        CountDownLatch latch = new CountDownLatch(1);

        AtomicReference<Throwable> errorRef = new AtomicReference<>();

        db.collection("users").document(testEmail).get()
                .addOnSuccessListener(documentSnapshot -> {
                    try {
                        if (documentSnapshot.exists()) {
                            User user = documentSnapshot.toObject(User.class);

                            assertNotNull("User should not be null", user);
                            assertEquals("comp2100@anu.edu.au", user.getUsername());
                            assertEquals("applicant", user.getRole().toString().toLowerCase());
                            assertEquals("comp2100", user.getPassword());
                            assertTrue(user.getAddress().contains("Canberra"));

                            assertNotEquals("comp6442@anu.edu.au", user.getUsername());
                        } else {
                            errorRef.set(new AssertionError("Document does not exist"));
                        }
                    } catch (Throwable e) {
                        errorRef.set(e);
                    } finally {
                        latch.countDown();
                    }
                })
                .addOnFailureListener(e -> {
                    errorRef.set(e);
                    latch.countDown();
                });

        boolean completed = latch.await(5, TimeUnit.SECONDS);
        assertTrue("Test did not complete in time", completed);

        if (errorRef.get() != null) {
            throw new AssertionError(errorRef.get());
        }
    }

}
