package com.example.smartpatentapplication;

import android.util.Log;

import com.google.firebase.firestore.*;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
/**
 * FirebasePatentDAO.java
 *
 * @Author: Zikang Tang (u7873868)
 *
 * This class provides methods for accessing and modifying patent data
 * stored in a Firebase Firestore database. It supports querying patents
 * by ID, loading multiple patents in batches, and uploading new patents.
 */
public class FirebasePatentDAO {

    private static final String TAG = "FirebasePatentDAO";
    private static final FirebaseFirestore db = FirebaseFirestore.getInstance();

    /**
     * Retrieves a single patent by its ID from Firestore and returns it via a callback.
     *
     * @param patentId  The Firestore document ID of the patent.
     * @param callback  The callback to return the retrieved Patent object or null.
     *
     * Returns: void (uses callback to return result asynchronously)
     */
    public void getPatentById(String patentId, PatentCallback callback) {
        DocumentReference docRef = FirebaseFirestore.getInstance()
                .collection("patents")
                .document(patentId);

        docRef.get().addOnSuccessListener(snapshot -> {
            if (snapshot.exists()) {
                String title = snapshot.getString("title");
                String applicantName = snapshot.getString("applicantName");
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

    /**
     * Retrieves a list of patents given their document IDs, with batch handling.
     *
     * @param ids       A list of Firestore document IDs to retrieve.
     * @param callback  The callback to return the list of loaded Patent objects.
     *
     * Returns: void (uses callback to return result asynchronously)
     */
    public static void getPatentsByIds(List<String> ids, PatentListCallback callback) {
        List<Patent> results = new ArrayList<>();
        Map<String, Integer> orderMap = new HashMap<>();
        for (int i = 0; i < ids.size(); i++) {
            orderMap.put(ids.get(i), i);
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

    /**
     * Splits a list of strings into batches of given size.
     *
     * @param ids        The original list to split.
     * @param batchSize  The maximum size of each batch.
     *
     * @return A list of sublists, each containing up to batchSize elements.
     */
    private static List<List<String>> splitIntoBatches(List<String> ids, int batchSize) {
        List<List<String>> batches = new ArrayList<>();
        for (int i = 0; i < ids.size(); i += batchSize) {
            batches.add(ids.subList(i, Math.min(i + batchSize, ids.size())));
        }
        return batches;
    }

    /**
     * Adds a new patent record to Firestore using the application number as document ID.
     *
     * @param patent  The Patent object to add.
     *
     * Returns: void
     */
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

    /**
     * Parses a Firestore document into a Patent object.
     *
     * @param doc  The Firestore DocumentSnapshot to parse.
     *
     * @return A Patent object if parsing is successful, otherwise null.
     */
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
