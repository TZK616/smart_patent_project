package com.example.smartpatentapplication;


/***
 * This class is used as a node to store patents, which will be composed of AVLtree
 * @author Tilun Meng
 * @version 1.0
 * @since 13 Apr
 */
public class AVLNode {
    public long key;
    public int height;
    public AVLNode left;
    public AVLNode right;

    public Patent p ;

    public AVLNode(Patent p) {
        this.key = p.subDateInLong() ;
        this.height = 1;
        this.p = p ;
    }
}
