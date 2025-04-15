package com.example.smartpatentapplication;

import org.junit.Before;
import org.junit.Test;

import java.util.Date;
import java.util.List;

import static org.junit.Assert.*;

public class AVLTreeTest {

    private AVLTree tree;
    private User user;

    @Before
    public void setUp() {
        tree = new AVLTree();
        user = new User();
        user.setUsername("test@user.com");
    }

    private Patent createPatent(String title, long sublong) {
        Patent patent = new Patent(title, user);
        patent.setSubmitDate(new Date(sublong));

        System.out.println("Created patent: " + title + " | submitDate = " + patent.getSubmitDate());

        return patent;
    }


    @Test
    public void testInsertAndInOrderTraversal() {
        Patent p1 = createPatent("Early", 1_000_000_000_000L);
        Patent p2 = createPatent("Middle", 1_100_000_000_000L);
        Patent p3 = createPatent("Late", 1_200_000_000_000L);

        tree.root = tree.insert(tree.root, p2);
        tree.root = tree.insert(tree.root, p3);
        tree.root = tree.insert(tree.root, p1);

        List<Patent> result = tree.inOrder(tree.root);

        assertEquals(3, result.size());
        assertEquals("Early", result.get(0).getTitle());
        assertEquals("Middle", result.get(1).getTitle());
        assertEquals("Late", result.get(2).getTitle());
    }

    @Test
    public void testEmptyTree() {
        List<Patent> result = tree.inOrder(tree.root);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testSingleNodeInsert() {
        Patent p = createPatent("Solo", 1_111_111_111_111L);
        tree.root = tree.insert(tree.root, p);

        List<Patent> result = tree.inOrder(tree.root);

        assertEquals(1, result.size());
        assertEquals("Solo", result.get(0).getTitle());
    }

    @Test
    public void testDuplicateKeyNotInserted() {
        long time = 1_234_567_890_000L;
        Patent p1 = createPatent("First", time);
        Patent p2 = createPatent("Second", time);

        tree.root = tree.insert(tree.root, p1);
        tree.root = tree.insert(tree.root, p2);

        List<Patent> result = tree.inOrder(tree.root);

        assertEquals(1, result.size());
        assertEquals("First", result.get(0).getTitle());
    }

    @Test
    public void testZigZagInsertion() {
        Patent p1 = createPatent("Z", 3_000L);
        Patent p2 = createPatent("X", 1_000L);
        Patent p3 = createPatent("Y", 2_000L);

        tree.root = tree.insert(tree.root, p1);
        tree.root = tree.insert(tree.root, p2);
        tree.root = tree.insert(tree.root, p3);

        List<Patent> result = tree.inOrder(tree.root);

        assertEquals(3, result.size());
        assertEquals("X", result.get(0).getTitle());
        assertEquals("Y", result.get(1).getTitle());
        assertEquals("Z", result.get(2).getTitle());
    }
}


