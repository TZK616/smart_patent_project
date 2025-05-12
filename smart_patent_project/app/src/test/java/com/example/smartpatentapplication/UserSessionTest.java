package com.example.smartpatentapplication;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Unit tests for the UserSession class, covering different user roles and state behaviors.
 *
 * Verifies correct transitions and permissions for:
 * - Applicant: can request and withdraw patents
 * - Approver: can approve and reject patents
 * - Guest: has no permission for any actions
 *
 * Uses reflection to reset the Singleton instance before each test.
 *
 * @author Jingwen Zhang
 */
public class UserSessionTest {
    private UserSession userSession;

    private User test1=new User();
    private User test2=new User();
    private User test3=null;
    private Patent patent;

    @Before
    public void setup() throws Exception {
        //Force reset of the UserSession singleton (to ensure each test case starts with a clean state)
        java.lang.reflect.Field instance = UserSession.class.getDeclaredField("instance");
        instance.setAccessible(true);
        instance.set(null, null);

        userSession=UserSession.getInstance(null);
        //set test1
        test1.setUsername("comp2100@anu.edu.au");
        test1.setRole(UserRole.APPLICANT);
        //set test2
        test2.setUsername("comp6442@anu.edu.au");
        test2.setRole(UserRole.APPROVER);
    }

    @Test
    public void testApplicant(){
        patent=new Patent("test",test1);
        userSession.login(test1);
        assertEquals("comp2100@anu.edu.au",userSession.getLoggedInUsername());
        assertTrue(userSession.request(patent));
        assertTrue(userSession.withdraw(patent));
        assertFalse(userSession.approve(patent));
        assertFalse(userSession.reject(patent));
       userSession.logout();
       assertNull(userSession.getLoggedInUsername());
    }

    @Test
    public void testApprover(){
        patent=new Patent("test",test2);
        userSession.login(test2);
        assertEquals("comp6442@anu.edu.au",userSession.getLoggedInUsername());
        assertFalse(userSession.request(patent));
        assertFalse(userSession.withdraw(patent));
        assertTrue(userSession.approve(patent));
        assertTrue(userSession.reject(patent));
        userSession.logout();
        assertNull(userSession.getLoggedInUsername());
    }

    @Test
    public void testGuest(){
        userSession.login(test3);
        assertNull(userSession.getLoggedInUsername());
        assertFalse(userSession.request(patent));
        assertFalse(userSession.withdraw(patent));
        assertFalse(userSession.approve(patent));
        assertFalse(userSession.reject(patent));
        assertFalse(userSession.logout());
    }

}
