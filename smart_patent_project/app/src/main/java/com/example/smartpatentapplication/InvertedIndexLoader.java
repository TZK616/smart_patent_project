package com.example.smartpatentapplication;

import android.content.Context;
import android.content.res.AssetManager;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

/**
 * Utility class to load inverted index AVL tree from a JSON file.
 */
public class InvertedIndexLoader {

    /**
     * Loads the inverted index from assets/invertedindexavltree.json and constructs an AVL tree.
     *
     * @param context the Android context
     * @return a populated InvertedIndexAVLTree
     */
    public static InvertedIndexAVLTree loadFromAssets(Context context) {
        InvertedIndexAVLTree tree = new InvertedIndexAVLTree();

        try {
            // 1. Read JSON file from assets
            AssetManager assetManager = context.getAssets();
            InputStream is = assetManager.open("invertedindexavltree.json");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            StringBuilder builder = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }

            String json = builder.toString();

            // 2. Parse JSON into Map<String, List<String>>
            Gson gson = new Gson();
            Type mapType = new TypeToken<Map<String, List<String>>>() {}.getType();
            Map<String, List<String>> index = gson.fromJson(json, mapType);

            // 3. Insert into AVL tree
            for (Map.Entry<String, List<String>> entry : index.entrySet()) {
                String keyword = entry.getKey();
                for (String patentId : entry.getValue()) {
                    tree.insert(keyword, patentId);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return tree;
    }

    public static InvertedIndexAVLTree loadFromFile(String filePath) {
        InvertedIndexAVLTree tree = new InvertedIndexAVLTree();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new java.io.FileInputStream(filePath)))) {
            StringBuilder builder = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }

            String json = builder.toString();

            Gson gson = new Gson();
            Type mapType = new TypeToken<Map<String, List<String>>>() {}.getType();
            Map<String, List<String>> index = gson.fromJson(json, mapType);

            for (Map.Entry<String, List<String>> entry : index.entrySet()) {
                String keyword = entry.getKey();
                for (String patentId : entry.getValue()) {
                    tree.insert(keyword, patentId);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return tree;
    }

}
