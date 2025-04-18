package com.example.smartpatentapplication;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class to save an InvertedIndexAVLTree into a flat JSON format.
 */
public class InvertedIndexSaver {

    /**
     * Saves the given InvertedIndexAVLTree into a JSON file as a keyword-to-patentIDs map.
     *
     * @param tree     the AVL tree to export
     * @param filePath the local file path to save the JSON
     */
    public static void saveToFile(InvertedIndexAVLTree tree, String filePath) {
        Map<String, List<String>> indexMap = new HashMap<>();
        tree.exportToMap(indexMap); // assumes tree has a method to export entries to Map

        try (FileWriter writer = new FileWriter(filePath)) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(indexMap, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}