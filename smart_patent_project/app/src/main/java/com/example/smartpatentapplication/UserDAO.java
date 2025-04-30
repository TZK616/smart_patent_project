package com.example.smartpatentapplication;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.JsonReader;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class UserDAO {
    private FirebaseFirestore dataBase;

//    private User user;

    public UserDAO() {
        dataBase=FirebaseFirestore.getInstance();
    }


    public void getUserByUsername(String targetUsername,UserCallback callback){
        DocumentReference docRef=dataBase.collection("users").document(targetUsername);
        docRef.get().addOnSuccessListener(documentSnapshot -> {
            if (documentSnapshot.exists()){
                String username = documentSnapshot.getString("username");
                String password = documentSnapshot.getString("password") ;
                String role = documentSnapshot.getString("role");
                String address = documentSnapshot.getString("address");
                String avatar = documentSnapshot.getString("avatar");
                User user=new User();
                user.setUsername(username);
                user.setPassword(password);
                user.setRole(UserRole.valueOf(role));
                user.setAddress(address);
                // The following part need changing by TiLun Meng, because of the change of input
//                Bitmap bitmap = loadBitmapFromDrawable(context, avatarName);
//                user.setProfilePic(bitmap);
//                user.setCaseSeqs(updateTree(context, user));
                updateTree(user, tree -> {
                    user.setCaseSeqs(tree);
                    callback.onUserRetrieved(user);
                });
                callback.onUserRetrieved(user);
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
                            String title = doc.getString("Title");
                            String appNo = doc.getString("Application Number");
                            Date submitDate = sdf.parse(doc.getString("Application Date"));
                            Date checkDate = sdf.parse(doc.getString("Publication Date"));
                            PatentStatus status = PatentStatus.valueOf(doc.getString("Status").toUpperCase());

                            Patent p = new Patent(title, currentUser, appNo, submitDate, checkDate, status);
                            tree.root = tree.insert(tree.root, p);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    callback.onAVLTreeRetrieved(tree);
                })
                .addOnFailureListener(e -> {
                    e.printStackTrace();
                    callback.onAVLTreeRetrieved(null);
                });
    }



    /**
     *    -----------------------------------
     */

}






