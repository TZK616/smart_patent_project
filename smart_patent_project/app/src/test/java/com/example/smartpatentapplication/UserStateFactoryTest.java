package com.example.smartpatentapplication;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for the UserStateFactory class.
 *
 * Verifies that the correct UserState is created based on user role:
 * - Null user or null role returns GuestState
 * - Applicant returns ApplicantState
 * - Approver returns ApproverState
 *
 * @author Jingwen Zhang
 */
public class UserStateFactoryTest {
    private UserSession userSession;

    public void setup() throws Exception {
        // Reset UserSession singleton
        java.lang.reflect.Field instance = UserSession.class.getDeclaredField("instance");
        instance.setAccessible(true);
        instance.set(null, null);

        userSession = UserSession.getInstance(null);
    }

    @Test
    public void testNullUserReturnsGuestState() {
        UserState state = UserStateFactory.createUserState(null, userSession);
        assertTrue(state instanceof GuestState);
    }

    @Test
    public void testNullRoleReturnsGuestState() {
        User user = new User();
        user.setUsername("nobody");
        user.setPassword("123");
        user.setRole(null);

        UserState state = UserStateFactory.createUserState(user, userSession);
        assertTrue(state instanceof GuestState);
    }

    @Test
    public void testApplicantReturnsApplicantState() {
        User user = new User();
        user.setUsername("comp2100@anu.edu.au");
        user.setPassword("comp2100");
        user.setRole(UserRole.APPLICANT);

        UserState state = UserStateFactory.createUserState(user,userSession);
        assertTrue(state instanceof ApplicantState);
    }

    @Test
    public void testApproverReturnsApproverState() {
        User user = new User();
        user.setUsername("comp6442@anu.edu.au");
        user.setPassword("comp6442");
        user.setRole(UserRole.APPROVER);

        UserState state = UserStateFactory.createUserState(user, userSession);
        assertTrue(state instanceof ApproverState);
    }


}
