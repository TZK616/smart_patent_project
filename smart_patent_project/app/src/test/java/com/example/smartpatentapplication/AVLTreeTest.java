package com.example.smartpatentapplication;

import org.junit.Before;
import org.junit.Test;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.Assert.*;

public class AVLTreeTest {

    private AVLTree tree;
    private User applicant;

    @Before
    public void setUp() {
        tree = new AVLTree();
        applicant = new User("user1@anu.edu.au", UserRole.APPLICANT);
    }

    private Patent createPatent(String title, String dateStr, PatentStatus status) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = sdf.parse(dateStr);
        String appNo = new SimpleDateFormat("yyyyMMddHHmmss").format(date);
        return new Patent(title, applicant, appNo, date, date, status);
    }

    @Test
    public void testInsertAndInOrderTraversal() throws Exception {
        Patent p1 = createPatent("Patent A", "2023-01-01", PatentStatus.SUBMITTED);
        Patent p2 = createPatent("Patent B", "2022-12-01", PatentStatus.SUBMITTED);
        Patent p3 = createPatent("Patent C", "2023-03-01", PatentStatus.SUBMITTED);

        tree.insert(p1);
        tree.insert(p2);
        tree.insert(p3);

        List<Patent> inOrder = tree.inOrder();

        assertEquals(3, inOrder.size());
        assertEquals("Patent B", inOrder.get(0).getTitle());
        assertEquals("Patent A", inOrder.get(1).getTitle());
        assertEquals("Patent C", inOrder.get(2).getTitle());
    }

    @Test
    public void testInOrderFilterByStatus() throws Exception {
        Patent p1 = createPatent("Patent A", "2023-01-01", PatentStatus.SUBMITTED);
        Patent p2 = createPatent("Patent B", "2023-02-01", PatentStatus.APPROVED);
        Patent p3 = createPatent("Patent C", "2023-03-01", PatentStatus.SUBMITTED);

        tree.insert(p1);
        tree.insert(p2);
        tree.insert(p3);

        List<Patent> submittedPatents = tree.inOrder(PatentStatus.SUBMITTED);

        assertEquals(2, submittedPatents.size());
        assertTrue(submittedPatents.stream().allMatch(p -> p.getStatus() == PatentStatus.SUBMITTED));
    }
    @Test(expected = IllegalArgumentException.class)
    public void testInsertNullPatentShouldThrow() {
        tree.insert(null);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testInsertPatentWithoutSubmitDateShouldThrow() {
        Patent p = new Patent("Invalid Patent", applicant);
        tree.insert(p);
    }
    @Test
    public void testInsertDuplicateNode_NoRotation() throws Exception {
        Patent p = createPatent("Patent D", "2023-01-01", PatentStatus.SUBMITTED);
        tree.insert(p);
        AVLNode before = tree.root;
        tree.insert(p);
        assertSame(before, tree.root);
    }
    @Test
    public void testRotateLeftWithBalancedChildren() throws Exception {
        Patent rootPatent = createPatent("P1", "2023-01-01", PatentStatus.SUBMITTED);
        Patent rightPatent = createPatent("P2", "2023-02-01", PatentStatus.SUBMITTED);

        AVLNode root = new AVLNode(rootPatent);
        AVLNode right = new AVLNode(rightPatent);
        root.right = right;

        AVLNode rotated = tree.rotateLeft(root);

        assertEquals("P2", rotated.p.getTitle());
        assertEquals("P1", rotated.left.p.getTitle());
        assertNull(rotated.right);
    }
    @Test
    public void testRotateRightWithBalancedChildren() throws Exception {
        Patent rootPatent = createPatent("P1", "2023-02-01", PatentStatus.SUBMITTED);
        Patent leftPatent = createPatent("P0", "2023-01-01", PatentStatus.SUBMITTED);

        AVLNode root = new AVLNode(rootPatent);
        AVLNode left = new AVLNode(leftPatent);
        root.left = left;

        AVLNode rotated = tree.rotateRight(root);

        assertEquals("P0", rotated.p.getTitle());
        assertEquals("P1", rotated.right.p.getTitle());
        assertNull(rotated.left);
    }
    @Test
    public void testGetBalanceWithNull() {
        assertEquals(0, tree.getBalance(null));
    }
    @Test
    public void testHeightAtOneLevel() throws Exception {
        Patent p = createPatent("P", "2023-01-01", PatentStatus.SUBMITTED);
        AVLNode node = new AVLNode(p);
        node.height = 1;
        assertEquals(1, tree.height(node));
    }
    @Test
    public void testInOrderFilterWithNoMatch() throws Exception {
        Patent p = createPatent("P", "2023-01-01", PatentStatus.APPROVED);
        tree.insert(p);

        List<Patent> result = tree.inOrder(PatentStatus.WITHDRAWN);
        assertTrue(result.isEmpty());
    }
}
