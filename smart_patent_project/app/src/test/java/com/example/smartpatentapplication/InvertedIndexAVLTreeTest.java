package com.example.smartpatentapplication;

import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.*;

public class InvertedIndexAVLTreeTest {

    private InvertedIndexAVLTree tree;

    @Before
    public void setUp() {
        tree = new InvertedIndexAVLTree();
    }

    private String rootKeyword(InvertedIndexAVLTree t) {
        try {
            Field fRoot = InvertedIndexAVLTree.class.getDeclaredField("root");
            fRoot.setAccessible(true);
            Object rootNode = fRoot.get(t);
            if (rootNode == null) return null;

            Field fKw = rootNode.getClass().getDeclaredField("keyword");
            fKw.setAccessible(true);
            return (String) fKw.get(rootNode);
        } catch (Exception e) {
            throw new AssertionError("Reflection failed", e);
        }
    }

    @Test
    public void testLLRotation() {
        tree.insert("c", "P1");
        tree.insert("b", "P2");
        tree.insert("a", "P3");

        assertEquals("b", rootKeyword(tree));
        assertEquals(new HashSet<>(Arrays.asList("P1")), tree.search("c"));
    }

    @Test
    public void testRRRotation() {
        tree.insert("a", "P1");
        tree.insert("b", "P2");
        tree.insert("c", "P3");

        assertEquals("b", rootKeyword(tree));
        assertEquals(new HashSet<>(Arrays.asList("P3")), tree.search("c"));
    }

    @Test
    public void testLRRotation() {
        tree.insert("c", "P1");
        tree.insert("a", "P2");
        tree.insert("b", "P3");

        assertEquals("b", rootKeyword(tree));
        // 验证结构完整
        assertEquals(new HashSet<>(Arrays.asList("P1")), tree.search("c"));
        assertEquals(new HashSet<>(Arrays.asList("P2")), tree.search("a"));
    }

    @Test
    public void testRLRotation() {
        tree.insert("a", "P1");
        tree.insert("c", "P2");
        tree.insert("b", "P3");

        assertEquals("b", rootKeyword(tree));
        assertEquals(new HashSet<>(Arrays.asList("P2")), tree.search("c"));
    }

    @Test
    public void testInsertDuplicatePatentIDs() {
        tree.insert("ai", "P1");
        tree.insert("ai", "P1");
        tree.insert("ai", "P2");

        Set<String> expected = new HashSet<>(Arrays.asList("P1", "P2"));
        assertEquals(expected, tree.search("ai"));
    }

    @Test
    public void testSearchNotFound() {
        assertTrue(tree.search("unknown").isEmpty());
    }
    
    @Test
    public void testGetAllKeywordsSorted() {
        tree.insert("beta", "P2");
        tree.insert("alpha", "P1");
        tree.insert("gamma", "P3");

        String[] kws = tree.getAllKeywords();
        assertArrayEquals(new String[]{"alpha", "beta", "gamma"}, kws);
    }
}

