package com.example.smartpatentapplication;
import org.junit.Before;
import org.junit.Test;

import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.Assert.*;

public class UserTest {

    private User user;
    private User otherUser;
    private Patent samplePatent;

    @Before
    public void setUp() throws Exception {
        user = new User("user1@anu.edu.au", UserRole.APPLICANT);
        otherUser = new User("user2@anu.edu.au", UserRole.APPROVER);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = sdf.parse("2023-01-01");
        String appNo = new SimpleDateFormat("yyyyMMddHHmmss").format(date);
        samplePatent = new Patent("Sample", user, appNo, date, date, PatentStatus.SUBMITTED);
    }
    @Test
    public void testInsertPatentToUserCreatesTree() {
        assertNull(user.getCaseSeqs());
        user.insertPatentToUser(samplePatent);
        assertNotNull(user.getCaseSeqs());
        assertEquals(1, user.getCaseSeqs().inOrder().size());
    }
    @Test
    public void testInsertPatentToUserAppendsToExistingTree() throws Exception {
        user.insertPatentToUser(samplePatent);

        Patent p2 = new Patent("Another", user,
                "20240101010101",
                new SimpleDateFormat("yyyyMMddHHmmss").parse("20240101010101"),
                new Date(),
                PatentStatus.APPROVED);

        user.insertPatentToUser(p2);

        assertEquals(2, user.getCaseSeqs().inOrder().size());
    }
    @Test
    public void testEqualsSameUsernameAndRole() {
        User u1 = new User("abc@anu.edu.au", UserRole.APPLICANT);
        User u2 = new User("abc@anu.edu.au", UserRole.APPLICANT);
        assertTrue(u1.equals(u2));
    }
    @Test
    public void testEqualsDifferentUsername() {
        assertFalse(user.equals(otherUser));
    }
    @Test
    public void testEqualsDifferentRole() {
        User diffRole = new User("user1@anu.edu.au", UserRole.APPROVER);
        assertFalse(user.equals(diffRole));
    }
    @Test
    public void testEqualsAgainstNullAndDifferentClass() {
        assertFalse(user.equals(null));
        assertFalse(user.equals("not a user"));
    }
    @Test
    public void testEqualsWhenUsernameIsNull() {
        User nullUser1 = new User();
        User nullUser2 = new User();
        nullUser1.setRole(UserRole.APPLICANT);
        nullUser2.setRole(UserRole.APPLICANT);
        assertFalse(nullUser1.equals(nullUser2));
    }
    @Test
    public void testHashCodeWithAndWithoutUsername() {
        assertEquals("user1@anu.edu.au".hashCode(), user.hashCode());

        User nullNameUser = new User();
        assertEquals(0, nullNameUser.hashCode());
    }
    @Test
    public void testSettersAndGetters() {
        user.setUsername("tester@anu.edu.au");
        user.setPassword("secure");
        user.setRole(UserRole.APPROVER);
        user.setAddress("Canberra");

        assertEquals("tester@anu.edu.au", user.getUsername());
        assertEquals("secure", user.getPassword());
        assertEquals(UserRole.APPROVER, user.getRole());
        assertEquals("Canberra", user.getAddress());

        AVLTree tree = new AVLTree();
        user.setCaseSeqs(tree);
        assertEquals(tree, user.getCaseSeqs());
    }
}
