package com.example.smartpatentapplication;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * InvertedIndexAVLTree.java
 *
 * Author: Zikang Tang (u7873868)
 *
 * This class implements an AVL Tree as an inverted index to store keywords and their associated patent IDs.
 * Each keyword is mapped to a set of patent IDs. The AVL Tree structure keeps the tree balanced for efficient
 * insertion and lookup operations.
 */
class InvertedIndexAVLTree {

    private boolean autoSaveEnabled = false;


    class Node {
        String keyword;
        Set<String> patentIDs; // or List<Patent>
        Node left, right;
        int height;

        Node(String keyword) {
            this.keyword = keyword;
            this.patentIDs = new HashSet<>();
            this.height = 1;
        }
    }

    private Node root;

    /**
     * Inserts a keyword-patentID pair into the AVL tree.
     *
     * @param keyword   The keyword to insert.
     * @param patentID  The patent ID associated with the keyword.
     */
    public void insert(String keyword, String patentID) {
        root = insert(root, keyword, patentID);
    }

    public void exportToMap(Map<String, List<String>> outputMap) {
        exportRecursive(root, outputMap);
    }

    private void exportRecursive(Node node, Map<String, List<String>> map) {
        if (node == null) return;
        exportRecursive(node.left, map);
        map.put(node.keyword, new ArrayList<>(node.patentIDs));
        exportRecursive(node.right, map);
    }

    private Node insert(Node node, String keyword, String patentID) {
        if (node == null) {
            Node newNode = new Node(keyword);
            newNode.patentIDs.add(patentID);
            return newNode;
        }

        int cmp = keyword.compareTo(node.keyword);
        if (cmp < 0) {
            node.left = insert(node.left, keyword, patentID);
        } else if (cmp > 0) {
            node.right = insert(node.right, keyword, patentID);
        } else {
            node.patentIDs.add(patentID);
            return node;
        }

        return balance(node);
    }

    public void setAutoSaveEnabled(boolean enabled) {
        this.autoSaveEnabled = enabled;
    }

    //This is an interface function called externally
    /**
     * Public insert function with autosave feature.
     *
     * @param keyword   The keyword to insert.
     * @param patentID  The associated patent ID.
     * @param filePath  The file path to save the index if autosave is enabled.
     */
    public void insert(String keyword, String patentID, String filePath) {
        root = insert(root, keyword, patentID);
        if (autoSaveEnabled && filePath != null && !filePath.isEmpty()) {
            InvertedIndexSaver.saveToFile(this, filePath);
        }
    }

    /**
     * Searches the tree for a keyword.
     *
     * @param keyword  The keyword to look up.
     * @return A set of patent IDs associated with the keyword (or empty set if not found).
     */
    public Set<String> search(String keyword) {
        Node node = searchNode(root, keyword);
        return node != null ? node.patentIDs : new HashSet<>();
    }

    private Node searchNode(Node node, String keyword) {
        if (node == null) return null;
        int cmp = keyword.compareTo(node.keyword);
        if (cmp < 0) return searchNode(node.left, keyword);
        if (cmp > 0) return searchNode(node.right, keyword);
        return node;
    }

    private int getHeight(Node node) {
        return node == null ? 0 : node.height;
    }

    // Obtain the balance factor
    private int getBalanceFactor(Node node) {
        return node == null ? 0 : getHeight(node.left) - getHeight(node.right);
    }

    // right rotation
    private Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // do rotate
        x.right = y;
        y.left = T2;

        // update height
        y.height = Math.max(getHeight(y.left), getHeight(y.right)) + 1;
        x.height = Math.max(getHeight(x.left), getHeight(x.right)) + 1;

        return x;
    }

    // left rotate
    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // do rotate
        y.left = x;
        x.right = T2;

        // update height
        x.height = Math.max(getHeight(x.left), getHeight(x.right)) + 1;
        y.height = Math.max(getHeight(y.left), getHeight(y.right)) + 1;

        return y;
    }

    // deal balance
    private Node balance(Node node) {
        if (node == null) return null;

        // update current node height
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));

        int balance = getBalanceFactor(node);

        // left left
        if (balance > 1 && getBalanceFactor(node.left) >= 0) {
            return rotateRight(node);
        }

        // left right
        if (balance > 1 && getBalanceFactor(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // right right
        if (balance < -1 && getBalanceFactor(node.right) <= 0) {
            return rotateLeft(node);
        }

        // right left
        if (balance < -1 && getBalanceFactor(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        // already balanced
        return node;
    }

    public String[] getAllKeywords(){
        List<String> resultList = new ArrayList<>();
        collectKeywords(root, resultList);

        return resultList.toArray(resultList.toArray(new String[0]));
    }
    public void collectKeywords(Node node, List<String> result){
        if(node == null) return;
        collectKeywords(node.left, result);
        result.add(node.keyword);
        collectKeywords(node.right,result);
    }
}
