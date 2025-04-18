package com.example.smartpatentapplication;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class UserTest {

    private User user;

    @Before
    public void setUp() {
        user = new User();
        user.setUsername("alice@example.com");
        user.setPassword("123456");
        user.setRole(UserRole.APPLICANT);
        user.setAddress("Sydney");
        user.setCaseSeqs(new AVLTree());


    }

    @Test
    public void testUsernameAndPassword() {
        assertEquals("alice@example.com", user.getUsername());
        assertEquals("123456", user.getPassword());
    }

    @Test
    public void testRoleAndAddress() {
        assertEquals(UserRole.APPLICANT, user.getRole());
        assertEquals("Sydney", user.getAddress());
    }


    @Test
    public void testCaseSeqsEmpty() {
        assertNotNull(user.getCaseSeqs());
        assertTrue(user.getCaseSeqs().inOrder(user.getCaseSeqs().root).isEmpty());
    }

    @Test
    public void testEqualsSameUsernameAndRole() {
        User another = new User("alice@example.com", UserRole.APPLICANT);
        assertTrue(user.equals(another));
    }

    @Test
    public void testEqualsDifferentUsername() {
        User another = new User("bob@example.com", UserRole.APPLICANT);
        assertFalse(user.equals(another));
    }

    @Test
    public void testEqualsNullCases() {
        User another = new User(null, UserRole.APPLICANT);
        assertFalse(user.equals(another));

        user.setUsername(null);
        assertFalse(user.equals(new User("alice@example.com", UserRole.APPLICANT)));
    }

    @Test
    public void testEqualsDifferentRole() {
        User approver = new User("alice@example.com", UserRole.APPROVER);
        assertFalse(user.equals(approver));
    }
}
