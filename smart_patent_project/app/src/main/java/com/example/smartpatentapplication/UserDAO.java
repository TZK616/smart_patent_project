package com.example.smartpatentapplication;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.JsonReader;

import com.google.firebase.firestore.DocumentReference;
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


//    public User loadUsersFromJson(Context context, String targetUsername) {
//        try {
//            InputStream is = context.getAssets().open("user_data.json");
//            JsonReader reader = new JsonReader(new InputStreamReader(is, StandardCharsets.UTF_8));
//
//            reader.beginArray();
//            while (reader.hasNext()) {
//
//                reader.beginObject();
//                String username = null, password = null, role = null, address = null, avatarName = null;
//
//                while (reader.hasNext()) {
//                    String name = reader.nextName();
//                    switch (name) {
//                        case "username":
//                            username = reader.nextString();
//                            break;
//                        case "password":
//                            password = reader.nextString();
//                            break;
//                        case "role":
//                            role = reader.nextString();
//                            break;
//                        case "address":
//                            address = reader.nextString();
//                            break;
//                        case "avatar":
//                            avatarName = reader.nextString();
//                            break;
//                        default:
//                            reader.skipValue();
//                            break;
//                    }
//                }
//                reader.endObject();
//
//                if (username != null && username.equals(targetUsername)) {
//
//                    User user = new User();
//                    user.setUsername(username);
//                    user.setPassword(password);
//                    user.setRole(UserRole.valueOf(role.toUpperCase()));
//                    user.setAddress(address);
//                    Bitmap bitmap = loadBitmapFromDrawable(context, avatarName);
//                    user.setProfilePic(bitmap);
//                    user.setCaseSeqs(updateTree(context, user));
//
//                    reader.close();
//                    return user;
//                }
//            }
//            reader.endArray();
//            reader.close();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return null;
//    }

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

    public AVLTree updateTree(Context context,User u) {
        // update the patents of the user
        return filterPatentsByUser(context,u);
    }

    /**
     *  update avltree from patent_data.json
     * @param context
     * @param currentUser the user who login
     * @return the avltree which include all the patents which user have (or the approver's work)
     */
    public AVLTree filterPatentsByUser(Context context, User currentUser) {
        AVLTree tree = new AVLTree();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.US);

        try {
            InputStream is = context.getAssets().open("patent_data.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String jsonStr = new String(buffer, StandardCharsets.UTF_8);
            JSONArray arr = new JSONArray(jsonStr);

            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);


                //String applicantName = obj.getString("Applicant Name");
                String AimName ;
                if(currentUser.role == UserRole.APPLICANT){
                    AimName = obj.getString("Applicant Name");
                } else if (currentUser.role == UserRole.APPROVER) {
                    AimName = obj.getString("Assignee");
                }else {
                    AimName = null ;
                }

                if (AimName.equals(currentUser.getUsername())) {

                    String title = obj.getString("Title");
                    String appNo = obj.getString("Application Number");
                    Date submitDate = sdf.parse(obj.getString("Application Date"));
                    Date checkDate = sdf.parse(obj.getString("Publication Date"));


                    PatentStatus status = PatentStatus.valueOf(obj.getString("Status").toUpperCase());


                    Patent p = new Patent(title, currentUser, appNo, submitDate, checkDate, status);
                    tree.root = tree.insert(tree.root,p);
                }


            }

        } catch (IOException | JSONException | ParseException e) {
            e.printStackTrace();
        }

        return tree;
    }


    /**
     *  just for test  -----------------------------------
     */
//    public User getUser() {
//        return user;
//    }

}






