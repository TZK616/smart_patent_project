package com.example.smartpatentapplication;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import java.util.Date;

// Unit tests for the Patent class.
public class PatentTest {

    private User Hannah;
    private User Rafayel;
    private Patent patent;

    /**
     * Set up common test data before each test.
     * Initialises one applicant (Hannah) and one approver (Rafayel),
     * and creates a new patent applied by Hannah.
     */
    @Before
    public void setUp() {
        Hannah = new User("Hannah",UserRole.APPLICANT);
        Hannah.setUsername("Hannah");
        Hannah.setRole(UserRole.APPLICANT);

        Rafayel = new User("Rafayel",UserRole.APPROVER);
        Rafayel.setUsername("Rafayel");
        Rafayel.setRole(UserRole.APPROVER);

        patent = new Patent("Love and Deep Space", Hannah);
    }

    /**
     * Test that the applicant can edit the patent before submission.
     */
    @Test
    public void testEditableBeforeSubmit() {
        assertTrue(patent.isEditableBy(Hannah));
    }

    /**
     * Test that other users (non-applicant) cannot edit the patent.
     */
    @Test
    public void testNotEditableByOtherUser() {
        assertFalse(patent.isEditableBy(Rafayel));
    }

    /**
     * Test the submission of a patent.
     * After submission, the applicant should no longer be able to edit the application.
     */
    @Test
    public void testSubmitPatent() {
        patent.submit();
        assertEquals("SUBMITTED", patent.getPatentStatus());
        assertFalse(patent.isEditableBy(Hannah));
    }

    /**
     * Test approval process.
     * Assigns approver, checks permission, approves, and verifies the new status.
     */
    @Test
    public void testApprovePatent() {
        patent.submit();
        patent.setApprover(Rafayel);
        assertTrue(patent.canApprove(Rafayel));

        patent.approve(Rafayel);
        assertEquals("APPROVED", patent.getPatentStatus());
    }

    /**
     * Test that the applicant can withdraw their patent application when it's in SUBMITTED state.
     */
    @Test
    public void testWithdrawByApplicant() {
        patent.submit();
        assertTrue(patent.canWithdraw(Hannah));

        patent.withdraw();
        assertEquals("WITHDRAWN", patent.getPatentStatus());
    }

    /**
     * Test that a submitted and approved patent cannot be withdrawn by the applicant who submitted the application.
     */
    @Test
    public void testCannotWithdrawAfterApprove() {
        patent.submit();
        patent.setApprover(Rafayel);
        patent.approve(Rafayel);
        assertFalse(patent.canWithdraw(Hannah));
    }

    /**
     * Test setting and retrieving the approver.
     */
    @Test
    public void testSetApprover() {
        patent.setApprover(Rafayel);
        assertEquals(Rafayel, patent.getApprover());
    }

    /**
     * Test getter methods: title and submitDate.
     */
    @Test
    public void testGetters() {
        assertEquals("Love and Deep Space", patent.getTitle());
        assertNull(patent.getSubmitDate());
    }

    /**
     * Test that setPatentStatus correctly sets SUBMITTED status and submission date.
     */
    @Test
    public void testSetPatentStatusSubmitted() {
        patent.setPatentStatus(PatentStatus.SUBMITTED);
        assertNotNull(patent.getSubmitDate());
    }

    /**
     * Test that setPatentStatus correctly sets APPROVED status and approval date.
     */
    @Test
    public void testSetPatentStatusApproved() {
        patent.setPatentStatus(PatentStatus.APPROVED);
        assertNotNull(patent.getApproveDate());
    }

    /**
     * Test that setPatentStatus correctly sets WITHDRAWN status and withdrawal date.
     */
    @Test
    public void testSetPatentStatusWithdrawn() {
        patent.setPatentStatus(PatentStatus.WITHDRAWN);
        assertNotNull(patent.getWithdrawDate());
    }

    /**
     * Test the reject() method sets the correct approver who rejected the application and REJECTED status.
     */
    @Test
    public void testRejectPatent() {
        patent.reject(Rafayel);
        assertEquals("REJECTED", patent.getPatentStatus());
        assertEquals(Rafayel, patent.getApprover());
    }

    /**
     * Test that getPatentStatus returns null before any status is set.
     */
    @Test
    public void testGetPatentStatusWhenNull() {
        assertNull(patent.getPatentStatus());
    }

    /**
     * Test that null users cannot edit the patent.
     */
    @Test
    public void testIsEditableByNullUser() {
        assertFalse(patent.isEditableBy(null));
    }

    /**
     * Test that the applicant cannot edit the patent after submission.
     */
    @Test
    public void testIsEditableByApplicantButAlreadySubmitted() {
        patent.submit();
        assertFalse(patent.isEditableBy(Hannah));
    }

    /**
     * Test setting and retrieving a new patent title.
     */
    @Test
    public void testSetAndGetTitle() {
        patent.setTitle("New Title");
        assertEquals("New Title", patent.getTitle());
    }

    /**
     * Test that withdrawal is not allowed if the patent is not in SUBMITTED state,
     * for example when the patent application has already been approved.
     */
    @Test
    public void testCanWithdrawApplicantButWrongStatus() {
        patent.setPatentStatus(PatentStatus.APPROVED); 
        assertFalse(patent.canWithdraw(Hannah));
    }
    /**
     * Test the application number generation and conversion to long after submission.
     */
    @Test
    public void testSubDateInLong() {
        patent.submit();
        long result = patent.subDateInLong();
        assertTrue(result > 0); // Just check it returns a valid long timestamp
    }

    /**
     * Test getting application number after submission.
     */
    @Test
    public void testGetApplicateNumber() {
        patent.submit();
        String number = patent.getApplicateNumber();
        assertNotNull(number);
    }

    /**
     * Test constructor that initializes with submitDate, checkDate, and status = APPROVED.
     */
    @Test
    public void testConstructorApprovedSetsApproveDate() {
        Date now = new Date();
        Patent p = new Patent("Approved Patent", Hannah, "123456", now, now, PatentStatus.APPROVED);
        assertEquals(now, p.getApproveDate());
    }

    /**
     * Test constructor that initializes with submitDate, checkDate, and status = WITHDRAWN.
     */
    @Test
    public void testConstructorWithdrawnSetsWithdrawDate() {
        Date now = new Date();
        Patent p = new Patent("Withdrawn Patent", Hannah, "123456", now, now, PatentStatus.WITHDRAWN);
        assertEquals(now, p.getWithdrawDate());
    }

    /**
     * Test canApprove() with specific email "comp6442@anu.edu.au".
     */
    @Test
    public void testCanApproveBySpecialEmailUser() {
        User specialUser = new User("CompAdmin", UserRole.APPROVER);
        specialUser.setUsername("comp6442@anu.edu.au");

        patent.submit();
        assertTrue(patent.canApprove(specialUser));
    }

    /**
     * Test the setSubmitDate() method, only intended for JUnit testing.
     */
    @Test
    public void testSetSubmitDateForJUnit() {
        Date customDate = new Date();
        patent.setSubmitDate(customDate);
        assertEquals(customDate, patent.getSubmitDate());
    }

    /**
     * Test the setApplicant() method and ensure getter reflects the change.
     */
    @Test
    public void testSetAndGetApplicant() {
        User newApplicant = new User("Alice", UserRole.APPLICANT);
        patent.setApplicant(newApplicant);
        assertEquals(newApplicant, patent.getApplicant());
    }
}
