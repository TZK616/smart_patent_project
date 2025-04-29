package com.example.smartpatentapplication;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreSettings;

import java.util.List;

public class FirebaseService {

    private static final String CLASS = "FirebaseService";

    private static FirebaseService instance;
    private FirebaseFirestore db;
    private FirebaseService() {
        db = FirebaseFirestore.getInstance();
    }

    // singleton
    public static synchronized FirebaseService getInstance() {
        if (instance == null) {
            instance = new FirebaseService();
        }
        return instance;
    }

    // for async functions
    public interface FirestoreCallback<T> {
        void onCallback(T result);
    }

    public FirebaseFirestore getDb() {
        return db;
    }
}
