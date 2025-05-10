package com.example.smartpatentapplication;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;

/***
 * This class implements AVLtree that stores patent data
 * @author Tilun Meng
 * @version 1.0
 * @since 13 Apr
 */

public class AVLTree {
    public AVLNode root;

    public int height(AVLNode node) {
        if(node == null){
            return 0 ;
        }else {
            return node.height;
        }
    }

    public int getBalance(AVLNode node) {
        if(node == null){
            return 0 ;
        }else {
            return height(node.left) - height(node.right) ;
        }
    }

    public AVLNode rotateRight(@NonNull AVLNode y) {
        AVLNode x = y.left;
        AVLNode Temp = x.right;
        x.right = y;
        y.left = Temp;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    public AVLNode rotateLeft(@NonNull AVLNode x) {
        AVLNode y = x.right;
        AVLNode Temp = y.left;
        y.left = x;
        x.right = Temp;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    public AVLNode insert(AVLNode node, Patent p) {
        if (p == null || p.getSubmitDate() == null) {
            throw new IllegalArgumentException("Patent must not be null and must have a submitDate.");
        }

        if (node == null){
            return new AVLNode(p);
        }
        if (p.subDateInLong()< node.key )
            node.left = insert(node.left, p);
        else if (p.subDateInLong() > node.key)
            node.right = insert(node.right, p);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        if (balance > 1 && p.subDateInLong()< node.key ){
            return rotateRight(node);
        }
        if (balance < -1 && p.subDateInLong() > node.key) {
            return rotateLeft(node);
        }
        if (balance > 1 && p.subDateInLong() > node.key) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (balance < -1 && p.subDateInLong()< node.key ) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    public void insert(Patent p) {
        root = insert(root, p);
    }

    /***
     * This function is used to (in-order)traverse all nodes
     * @param node The root node of the tree being traversed
     * @return An ArrayList which stores all nodes containing patents
     */
    public List<Patent> inOrder(AVLNode node) {
        List<Patent> result = new ArrayList<>();
        inOrderHelper(node, result);
        return result;
    }

    public List<Patent> inOrder() {
        List<Patent> result = new ArrayList<>();
        inOrderHelper(root, result);
        return result;
    }

    private void inOrderHelper(AVLNode node, List<Patent> list) {
        if (node != null) {
            inOrderHelper(node.left, list);
            if (node.p != null) {
                list.add(node.p);
            } else {
                System.out.println(" Warning: AVLNode.p is null at key = " + node.key);
            }
            inOrderHelper(node.right, list);
        }
    }

    public List<Patent> inOrder(PatentStatus ps) {
        List<Patent> allPatents = inOrder();
        List<Patent> filtered = new ArrayList<>();

        for (Patent p : allPatents) {
            if (p.getStatus() == ps) {
                filtered.add(p);
            }
        }

        return filtered;
    }


}
