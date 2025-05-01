package com.example.smartpatentapplication;

import android.util.Log;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class InvertedIndexFirebaseUpdater {
    public static void addPatentToIndex(String keyword, String patentId) {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference ref = db.collection("inverted_index").document(keyword);

        ref.update("doc_ids", FieldValue.arrayUnion(patentId))
                .addOnSuccessListener(aVoid -> Log.d("IndexUpdate", "Added " + patentId + " to " + keyword))
                .addOnFailureListener(e -> {
                    // 如果 keyword 不存在，创建新文档
                    Map<String, Object> data = new HashMap<>();
                    data.put("doc_ids", Arrays.asList(patentId));
                    ref.set(data);
                });
    }
}
