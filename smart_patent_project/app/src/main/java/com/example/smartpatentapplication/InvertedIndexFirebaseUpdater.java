package com.example.smartpatentapplication;

import android.util.Log;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
/**
 * InvertedIndexFirebaseUpdater.java
 *
 * @Author: Zikang Tang (u7873868)
 *
 * This class provides a utility to update the inverted index stored in Firebase Firestore.
 * Specifically, it adds a (keyword, patentId) association to the "inverted_index" collection.
 * If the keyword document already exists, it appends the patentId to the "doc_ids" array.
 * If it does not exist, it creates a new document with the given keyword and patentId.
 */
public class InvertedIndexFirebaseUpdater {
    /**
     * Adds a patent ID to the inverted index under the specified keyword in Firestore.
     * If the document for the keyword exists, it appends to the "doc_ids" field.
     * If it does not exist, it creates a new document with the initial ID.
     *
     * @param keyword   The keyword to index (used as Firestore document ID).
     * @param patentId  The associated patent ID to store.
     *
     * Returns: void (asynchronous Firestore update)
     */
    public static void addPatentToIndex(String keyword, String patentId) {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference ref = db.collection("inverted_index").document(keyword);

        ref.update("doc_ids", FieldValue.arrayUnion(patentId))
                .addOnSuccessListener(aVoid -> Log.d("IndexUpdate", "Added " + patentId + " to " + keyword))
                .addOnFailureListener(e -> {
                    Map<String, Object> data = new HashMap<>();
                    data.put("doc_ids", Arrays.asList(patentId));
                    ref.set(data);
                });
    }
}
