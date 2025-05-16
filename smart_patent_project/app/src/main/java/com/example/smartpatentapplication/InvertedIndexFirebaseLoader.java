package com.example.smartpatentapplication;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;
/**
 * InvertedIndexFirebaseLoader.java
 *
 * @Author: Zikang Tang (u7873868)
 *
 * This class is responsible for loading an inverted index (AVL tree) structure from a Firebase Firestore collection.
 * The collection "inverted_index" stores keywords as document IDs and a list of associated patent IDs as field "doc_ids".
 * The data is loaded into a locally constructed InvertedIndexAVLTree and returned via a callback.
 */
public class InvertedIndexFirebaseLoader {
    public static void loadFromFirebase(FirebaseLoadCallback callback){
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        InvertedIndexAVLTree tree = new InvertedIndexAVLTree();

        db.collection("inverted_index").get().addOnSuccessListener(snapshot -> {
            for(DocumentSnapshot doc : snapshot){
                String keyword = doc.getId();
                List<String> patentIds = (List<String>) doc.get("doc_ids");

                if(patentIds != null){
                    for(String id : patentIds){
                        tree.insert(keyword,id);
                    }
                }

            }
            callback.onTreeLoaded(tree);
        }).addOnFailureListener(e->{
            e.printStackTrace();
            callback.onTreeLoaded(tree);
        });

    }
    public interface FirebaseLoadCallback{
        void onTreeLoaded(InvertedIndexAVLTree tree);
    }
}
