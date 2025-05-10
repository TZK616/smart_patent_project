package com.example.smartpatentapplication;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.JsonReader;
import android.util.Log;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class UserDAO {
    private FirebaseFirestore dataBase;

    private final QueryTokenizer tokenizer = new QueryTokenizer();
    private final QueryParser parser = new QueryParser();

    // A predefined list of approver usernames.
    // These users are assigned as the assignees for every submitted patent.
    private static final String APPROVER_USERNAMES = "comp6442@anu.edu.au";

    public UserDAO() {
        dataBase=FirebaseFirestore.getInstance();
    }


    public void getUserByUsername(String targetUsername,UserCallback callback){
        DocumentReference docRef=dataBase.collection("users").document(targetUsername);
        docRef.get().addOnSuccessListener(documentSnapshot -> {
            if (documentSnapshot.exists()){
                String username = documentSnapshot.getString("username");
                String role = documentSnapshot.getString("role");
                String address = documentSnapshot.getString("address");
                String avatar = documentSnapshot.getString("avatar");
                User user=new User();
                user.setUsername(username);
                user.setRole(UserRole.valueOf(role));
                user.setAddress(address);
                updateTree(user, tree -> {
                    user.setCaseSeqs(tree);
                    callback.onUserRetrieved(user);
                });
            }
            else{
                callback.onUserRetrieved(null);
            }
        }).addOnFailureListener(e -> {
            callback.onUserRetrieved(null);
        });
    }

    public interface UserCallback {
        void onUserRetrieved(User user);
    }

    public interface AVLCallback {
        void onAVLTreeRetrieved(AVLTree tree);
    }

    /**
     *
     * @param context
     * @param avatarFileName the picture resource
     * @return the picture  of user in Bitmap
     */
    public Bitmap loadBitmapFromDrawable(Context context, String avatarFileName) {

        //String resourceName = avatarFileName.replaceAll("\\.png", "");
        String resourceName = avatarFileName ;

        @SuppressWarnings("DiscouragedApi")
        int resId = context.getResources().getIdentifier(resourceName, "drawable", context.getPackageName());

        if (resId != 0) {
            return BitmapFactory.decodeResource(context.getResources(), resId);
        } else {
            return BitmapFactory.decodeResource(context.getResources(), R.drawable.login);
        }
    }

    public void updateTree(User u, AVLCallback callback) {
        filterPatentsByUserFromFirebase(u, callback);
    }

    /**
     *  update avltree from Firebase patents collection
     * @param currentUser the user who login
     */
    public void filterPatentsByUserFromFirebase(User currentUser, AVLCallback callback) {
        FirebaseFirestore db = FirebaseService.getInstance().getDb();
        AVLTree tree = new AVLTree();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        sdf.setTimeZone(TimeZone.getTimeZone("Australia/Sydney"));

        String fieldToCheck;
        if (currentUser.getRole() == UserRole.APPLICANT) {
            fieldToCheck = "Applicant Name";
        } else if (currentUser.getRole() == UserRole.APPROVER) {
            fieldToCheck = "Assignee";
        } else {
            callback.onAVLTreeRetrieved(tree);
            return;
        }

        db.collection("patents")
                .whereEqualTo(fieldToCheck, currentUser.getUsername())
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    for (DocumentSnapshot doc : queryDocumentSnapshots.getDocuments()) {
                        try {
                            Log.d("TAG_FIREBASE_PARSE",
                                    "ok  id=" + doc.getId() + "  data=" + doc.getData());

                            String title = doc.getString("Title");
                            String appNo = doc.getString("Application Number");
                            String applicantName = doc.getString("Applicant Name");
                            User applicant = new User(applicantName, UserRole.APPLICANT);

                            String rawSubmitDate = doc.getString("Application Date");
                            Log.d("FirebaseDateCheck", "Raw date string = " + rawSubmitDate);
                            Date submitDate = null;
                            if (rawSubmitDate != null) {
                                submitDate = sdf.parse(rawSubmitDate);
                            }
                            Log.d("FirebaseDateCheck", "Parsed Date = " + submitDate);

                            Date checkDate = null;
                            PatentStatus status = PatentStatus.valueOf(doc.getString("Status").toUpperCase());
                            if(status == PatentStatus.APPROVED || status == PatentStatus.REJECTED){
                                String checkDateStr = doc.getString("Publication Date");
                                if (checkDateStr != null && !checkDateStr.trim().isEmpty()) {
                                    checkDate = sdf.parse(checkDateStr);
                                }
                            } else if (status == PatentStatus.SUBMITTED) {
                                DateTimeFormatter submittedDateFormatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
                                LocalDateTime submittedTime = LocalDateTime.parse(appNo, submittedDateFormatter);
                                LocalDateTime now = LocalDateTime.now();

                                Duration duration = Duration.between(submittedTime, now);
                                if (duration.toMinutes() >= 15) {
                                    Log.d("Trigger Auto-Rejection", "Submitted more than 15 minutes ago, trigger auto rejection!");
                                    status = PatentStatus.REJECTED;
                                    uploadPatent(new Patent(title, applicant, appNo, submitDate, checkDate, status));
                                }
                            }
                            Log.d("TAG_FIREBASE_PARSE",
                                    "ok  id=" + doc.getId() + "  data=" + doc.getData());
                            Patent p = new Patent(title, applicant, appNo, submitDate, checkDate, status);
                            tree.root = tree.insert(tree.root, p);
                        } catch (Exception e) {
                            Log.e("TAG_FIREBASE_PARSE",
                                    "fail id=" + doc.getId() + "  data=" + doc.getData(), e);
                            e.printStackTrace();
                        }
                    }
                    callback.onAVLTreeRetrieved(tree);
                })
                .addOnFailureListener(e -> {
                    Log.e("TAG_FIREBASE_PARSE", "query failed", e);
                    e.printStackTrace();
                    callback.onAVLTreeRetrieved(null);
                });
    }


    /**
     * Uploads or updates the given patent in the "patents" collection of Firebase Firestore.
     *
     * If the patent is newly submitted, it will be created.
     * If the patent already exists (based on Application Number), its status and other details will be updated.
     *
     * The Application Number is used as the unique document ID.
     */
    public void uploadPatent(Patent patent) {
        if (patent == null) return;

        Map<String, Object> patentData = new HashMap<>();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        sdf.setTimeZone(TimeZone.getTimeZone("Australia/Sydney"));

        patentData.put("Application Number", patent.getApplicateNumber());
        patentData.put("Title", patent.getTitle());
        patentData.put("Application Date", sdf.format(patent.getSubmitDate()));
        patentData.put("Status", patent.getStatus().toString());
        patentData.put("Assignee", APPROVER_USERNAMES);

        if (patent.getApproveDate() != null) {
            patentData.put("Publication Date", sdf.format(patent.getApproveDate()));
        } else {
            patentData.put("Publication Date", "");
        }

        patentData.put("Applicant Name", patent.getApplicant().getUsername());

        List<String> tokens = tokenizer.tokenize(patent.getTitle());
        ParsedQuery query = parser.parse(tokens);
        List<String> keywords = query.getKeyword();
        String patentId = patent.getApplicateNumber();

        for (String keyword : keywords) {
            if (MainActivity.globalIndexTree != null) {
                MainActivity.globalIndexTree.insert(keyword.toLowerCase().trim(), patentId);
            }
        }

        dataBase.runTransaction(transaction -> {
            if (patentId == null || patentId.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid patent ID");
            }

            DocumentReference patentRef = dataBase.collection("patents").document(patentId);
            DocumentSnapshot snapshot = transaction.get(patentRef);
            transaction.set(patentRef, patentData);

            // write in inverted_index
            for (String keyword : keywords) {
                DocumentReference indexRef = dataBase.collection("inverted_index").document(keyword);

                List<String> currentIds;
                if (snapshot.exists() && snapshot.contains("doc_ids")) {
                    currentIds = (List<String>) snapshot.get("doc_ids");
                    if (!currentIds.contains(patentId)) {
                        currentIds.add(patentId);
                    }
                } else {
                    currentIds = new ArrayList<>();
                    currentIds.add(patentId);
                }

                Map<String, Object> indexData = new HashMap<>();
                indexData.put("doc_ids", currentIds);
                transaction.set(indexRef, indexData);
            }

            return null;

        }).addOnSuccessListener(aVoid -> {
            Log.d("Transaction","Success!");
        }).addOnFailureListener(e->{
            Log.w("Transaction","Failure.",e);
        });

//        dataBase.collection("patents")
//                .document(patent.getApplicateNumber())
//                .set(patentData)
//                .addOnSuccessListener(aVoid -> {
//                    System.out.println("Patent successfully uploaded or updated!");
//                })
//                .addOnFailureListener(e -> {
//                    System.out.println("Error uploading patent: " + e.getMessage());
//                });
    }
}






