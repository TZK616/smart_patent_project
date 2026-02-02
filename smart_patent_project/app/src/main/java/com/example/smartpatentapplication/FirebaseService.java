package com.example.smartpatentapplication;

/**
 * Creates a service to connect with firebase.
 *
 * @author Wenyu Dai
 */

import com.google.firebase.firestore.FirebaseFirestore;

public class FirebaseService {

    private static final String CLASS = "FirebaseService";

    private static FirebaseService instance;
    private FirebaseFirestore db;
    private FirebaseService() {
        db = FirebaseFirestore.getInstance();
    }

    /**
     * Uses singleton to prevent multi-connections to the firebase
     * @return FirebaseService
     */
    public static synchronized FirebaseService getInstance() {
        if (instance == null) {
            instance = new FirebaseService();
        }
        return instance;
    }

    public FirebaseFirestore getDb() {
        return db;
    }
}
