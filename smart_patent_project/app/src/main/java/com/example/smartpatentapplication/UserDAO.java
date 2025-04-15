package com.example.smartpatentapplication;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class UserDAO {

    private List<User> users;

    public UserDAO(Context context) {
        users = loadUsersFromJson(context);
    }

    /**
     *
     * @param context
     * @return all the users store in json
     */
    private List<User> loadUsersFromJson(Context context) {
        List<User> userList = new ArrayList<>();
        try {
            InputStream is = context.getAssets().open("user_data.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String jsonStr = new String(buffer, StandardCharsets.UTF_8);
            JSONArray jsonArray = new JSONArray(jsonStr);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);

                User user = new User();
                user.setUsername(obj.getString("username"));
                user.setPassword(obj.getString("password"));
                user.setRole(UserRole.valueOf(obj.getString("role").toUpperCase()));
                user.setAddress(obj.getString("address"));
                Bitmap bitmap = loadBitmapFromDrawable(context, obj.getString("avatar"));
                user.setProfilePic(bitmap);

                userList.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return userList;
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

    public User getUserByUsername(String username){
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return u ;
            }
        }
        return null ;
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
                    long appNo = Long.parseLong(obj.getString("Application Number"));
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
    public List<User> getUsers() {
        return users;
    }




}






