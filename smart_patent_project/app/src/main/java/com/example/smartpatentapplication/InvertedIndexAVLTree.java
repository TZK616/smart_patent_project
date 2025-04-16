package com.example.smartpatentapplication;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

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

    //这个是外部调用的接口函数
    public void insert(String keyword, String patentID, String filePath) {
        root = insert(root, keyword, patentID);
        if (autoSaveEnabled && filePath != null && !filePath.isEmpty()) {
            InvertedIndexSaver.saveToFile(this, filePath);
        }
    }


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

    // 获取平衡因子
    private int getBalanceFactor(Node node) {
        return node == null ? 0 : getHeight(node.left) - getHeight(node.right);
    }

    // 右旋
    private Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // 执行旋转
        x.right = y;
        y.left = T2;

        // 更新高度
        y.height = Math.max(getHeight(y.left), getHeight(y.right)) + 1;
        x.height = Math.max(getHeight(x.left), getHeight(x.right)) + 1;

        return x;
    }

    // 左旋
    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // 执行旋转
        y.left = x;
        x.right = T2;

        // 更新高度
        x.height = Math.max(getHeight(x.left), getHeight(x.right)) + 1;
        y.height = Math.max(getHeight(y.left), getHeight(y.right)) + 1;

        return y;
    }

    // 平衡处理
    private Node balance(Node node) {
        if (node == null) return null;

        // 更新当前节点高度
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));

        int balance = getBalanceFactor(node);

        // 左左情况
        if (balance > 1 && getBalanceFactor(node.left) >= 0) {
            return rotateRight(node);
        }

        // 左右情况
        if (balance > 1 && getBalanceFactor(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // 右右情况
        if (balance < -1 && getBalanceFactor(node.right) <= 0) {
            return rotateLeft(node);
        }

        // 右左情况
        if (balance < -1 && getBalanceFactor(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        // 已经平衡
        return node;
    }
}
