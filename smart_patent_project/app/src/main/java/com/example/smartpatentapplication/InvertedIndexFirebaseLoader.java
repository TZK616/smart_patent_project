package com.example.smartpatentapplication;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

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
