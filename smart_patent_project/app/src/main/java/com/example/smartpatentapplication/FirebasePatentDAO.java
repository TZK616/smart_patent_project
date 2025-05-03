package com.example.smartpatentapplication;

import android.util.Log;

import com.google.firebase.firestore.*;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class FirebasePatentDAO {

    private static final String TAG = "FirebasePatentDAO";
    private static final FirebaseFirestore db = FirebaseFirestore.getInstance();

    public void getPatentById(String patentId, PatentCallback callback) {
        DocumentReference docRef = FirebaseFirestore.getInstance()
                .collection("patents")
                .document(patentId);

        docRef.get().addOnSuccessListener(snapshot -> {
            if (snapshot.exists()) {
                String title = snapshot.getString("title");
                String applicantName = snapshot.getString("applicantName"); // 注意字段名匹配
                String publicationDate = snapshot.getString("publicationDate");

                Date approveDate = null;
                try {
                    approveDate = new SimpleDateFormat("dd/MM/yyyy").parse(publicationDate);
                } catch (Exception e) {
                    e.printStackTrace();
                }

                Patent patent = new Patent(
                        title,
                        new User(applicantName, UserRole.APPLICANT),
                        patentId,
                        null,
                        approveDate,
                        PatentStatus.APPROVED
                );

                callback.onPatentRetrieved(patent);
            } else {
                callback.onPatentRetrieved(null);
            }
        }).addOnFailureListener(e -> {
            callback.onPatentRetrieved(null);
        });
    }

    public static void getPatentsByIds(List<String> ids, PatentListCallback callback) {
        List<Patent> results = new ArrayList<>();
        Map<String, Integer> orderMap = new HashMap<>();
        for (int i = 0; i < ids.size(); i++) {
            orderMap.put(ids.get(i), i); // 记录排序
        }

        List<List<String>> batches = splitIntoBatches(ids, 10);
        AtomicInteger remaining = new AtomicInteger(batches.size());

        for (List<String> batch : batches) {
            db.collection("patents")
                    .whereIn(FieldPath.documentId(), batch)
                    .get()
                    .addOnSuccessListener(snapshot -> {
                        synchronized (results) {
                            for (DocumentSnapshot doc : snapshot) {
                                Patent p = parsePatentFromDoc(doc);
                                if (p != null) results.add(p);
                            }
                        }
                        if (remaining.decrementAndGet() == 0) {
                            results.sort(Comparator.comparingInt(p -> orderMap.get(p.getApplicateNumber())));
                            callback.onPatentsLoaded(results);
                        }
                    })
                    .addOnFailureListener(e -> {
                        Log.e(TAG, "Failed to load patent batch", e);
                        if (remaining.decrementAndGet() == 0) {
                            callback.onPatentsLoaded(results);
                        }
                    });
        }
    }

    private static List<List<String>> splitIntoBatches(List<String> ids, int batchSize) {
        List<List<String>> batches = new ArrayList<>();
        for (int i = 0; i < ids.size(); i += batchSize) {
            batches.add(ids.subList(i, Math.min(i + batchSize, ids.size())));
        }
        return batches;
    }

    public static void addPatent(Patent patent) {
        if (patent == null) return;

        Map<String, Object> data = new HashMap<>();
        data.put("title", patent.getTitle());
        data.put("applicantName", patent.getApplicant().getUsername());
        data.put("publicationDate", new SimpleDateFormat("dd/MM/yyyy").format(patent.getApproveDate()));
        data.put("status", patent.getStatus().toString());
        data.put("applicationNumber", patent.getApplicateNumber());

        db.collection("patents")
                .document(patent.getApplicateNumber())
                .set(data)
                .addOnSuccessListener(aVoid -> Log.d(TAG, "Patent added successfully"))
                .addOnFailureListener(e -> Log.e(TAG, "Failed to add patent", e));
    }

    public static Patent parsePatentFromDoc(DocumentSnapshot doc) {
        try {
            String id = doc.getId();
            String title = doc.getString("Title");
            String applicantName = doc.getString("Applicant Name");
            String dateStr = doc.getString("Application Date");
            String statusStr = doc.getString("Status");

            Date approveDate = null;
            if (dateStr != null) {
                approveDate = new SimpleDateFormat("dd/MM/yyyy").parse(dateStr);
            }

            User applicant = new User(applicantName, UserRole.APPLICANT);
            PatentStatus status = PatentStatus.valueOf(
                    statusStr != null ? statusStr.toUpperCase() : "APPROVED"
            );

            return new Patent(title, applicant, id, null, approveDate, status);

        } catch (Exception e) {
            Log.e(TAG, "Error parsing patent document", e);
            return null;
        }
    }



}
