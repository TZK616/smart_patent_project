package com.example.smartpatentapplication;

import static org.junit.Assert.*;

import android.content.Context;
import android.util.Log;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.SetOptions;
import com.google.firebase.firestore.util.Consumer;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@RunWith(AndroidJUnit4.class)
public class UserDAOTest {

    private Context context;
    private final String TEST_USERNAME = "meng1@patent.edu";
    private final QueryTokenizer tokenizer = new QueryTokenizer();
    private final QueryParser parser = new QueryParser();

    @Before
    public void setup() {
        context = ApplicationProvider.getApplicationContext();
    }

    @Test
    public void testGetUserByUsername_fetchesUserAndTree() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        UserDAO dao = new UserDAO();
        String testUsername = "hu1@patent.edu";

        dao.getUserByUsername(testUsername, user -> {
            try {
                assertNotNull("User should not be null", user);
                assertEquals("Username mismatch", testUsername, user.getUsername());
                assertEquals("UserRole mismatch", UserRole.APPLICANT, user.getRole());

                // Verify AVLTree is initiated and load the patent data
                AVLTree tree = user.getCaseSeqs();
                assertNotNull("caseSeqs (AVLTree) should not be null", tree);
                List<Patent> patents = tree.inOrder();
                assertNotNull("Patent list should not be null", patents);
                assertFalse("Patent list should not be empty", patents.isEmpty());

                boolean foundKnownPatent = false;
                for (Patent p : patents) {
                    if (p.getTitle().toLowerCase().contains("smart patent") || p.getApplicant().getUsername().equals(testUsername)) {
                        foundKnownPatent = true;
                        break;
                    }
                }
                assertTrue("Should contain at least one known patent", foundKnownPatent);

            } finally {
                latch.countDown();
            }
        });

        assertTrue("getUserByUsername() timed out", latch.await(10, TimeUnit.SECONDS));
    }


    @Test
    public void testUpdateTreeFromUpdatedUserDAO() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        UserDAO dao = new UserDAO();

        dao.getUserByUsername(TEST_USERNAME, user -> {
            assertNotNull("User should not be null", user);
            assertEquals(TEST_USERNAME, user.getUsername());
            assertNotNull("User role should not be null", user.getRole());

            dao.updateTree(user, tree -> {
                try {
                    assertNotNull("Returned AVL tree should not be null", tree);

                    List<Patent> patents = tree.inOrder();
                    assertNotNull("Patent list should not be null", patents);
                    assertFalse("Patent list should not be empty", patents.isEmpty());

                    for (Patent p : patents) {
                        assertNotNull("Patent title should not be null", p.getTitle());
                        assertNotNull("Application Number should not be null", p.getApplicateNumber());
                        assertNotNull("Submit date should not be null", p.getSubmitDate());
                        assertNotNull("Status should not be null", p.getStatus());

                        if (p.getStatus() == PatentStatus.REJECTED && p.getSubmitDate() != null) {
                            long minutesSinceSubmit = Duration.between(
                                    LocalDateTime.parse(p.getApplicateNumber(), DateTimeFormatter.ofPattern("yyyyMMddHHmmss")),
                                    LocalDateTime.now()
                            ).toMinutes();
                            assertTrue("REJECTED status should only be triggered after 15 minutes", minutesSinceSubmit >= 15);
                        }
                    }
                } catch (Exception e) {
                    fail("Unexpected exception during callback: " + e.getMessage());
                } finally {
                    latch.countDown();
                }
            });
        });

        assertTrue("updateTree timed out", latch.await(15, TimeUnit.SECONDS));
    }


    @Test
    public void testUpdateTreeForUser() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        UserDAO dao = new UserDAO();

        dao.getUserByUsername(TEST_USERNAME, user -> {
            assertNotNull("User should not be null", user);

            dao.updateTree(user, tree -> {
                try {
                    assertNotNull("Returned AVL tree should not be null", tree);
                    List<Patent> patents = tree.inOrder(tree.root);
                    assertNotNull("Patent list should not be null", patents);
                    assertFalse("Patent list should not be empty", patents.isEmpty());

                    assertEquals("smart patent app", tree.root.p.getTitle());
                } finally {
                    latch.countDown();
                }
            });
        });

        assertTrue("updateTree timed out", latch.await(10, TimeUnit.SECONDS));
    }

    @Test
    public void testUploadPatent_andUpdateTreeTogetherWithValidId() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        UserDAO dao = new UserDAO();

        // Create a real user object (already exists in Firestore)
        User user = new User();
        user.setUsername("hu1@patent.edu");
        user.setRole(UserRole.APPLICANT);
        user.setAddress("H Applicant Road Canberra ACT 2600 Australia");

        // Construct a patent and use .submit() to generate valid Application Number
        String title = "Love and deep space Rafayel loving me test";
        Patent patent = new Patent(title, user);
        patent.submit(); // Auto-sets submitDate and generates Application Number

        String generatedAppNumber = patent.getApplicateNumber(); // Save for later comparison

        // Upload the patent
        dao.uploadPatent(patent);

        // Wait a bit for Firebase to finish uploading
        Thread.sleep(2000);

        // Retrieve updated AVL tree and validate
        dao.updateTree(user, tree -> {
            try {
                assertNotNull("AVL tree should not be null", tree);
                List<Patent> patentList = tree.inOrder(tree.root);
                assertNotNull("Patent list should not be null", patentList);

                boolean found = false;
                for (Patent p : patentList) {
                    if (p.getApplicateNumber().equals(generatedAppNumber)) {
                        found = true;
                        assertEquals("Title mismatch", "Love and deep space Rafayel loving me test", p.getTitle());
                        assertEquals("Status mismatch", PatentStatus.SUBMITTED, p.getStatus());
                        break;
                    }
                }

                assertTrue("Patent not found in AVL tree after upload", found);
            } finally {
                deletePatentByTitle(generatedAppNumber, title);
                latch.countDown();
            }
        });

        assertTrue("Test timed out", latch.await(10, TimeUnit.SECONDS));

    }

    // this is created only for deleting test data, the application does not involve deletion logics
    public void deletePatentByTitle(String applicateNumber, String title) {
        List<String> tokens = tokenizer.tokenize(title);
        ParsedQuery query = parser.parse(tokens);
        List<String> keywords = query.getKeyword();

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        // Step 1: Delete the patent document
        db.collection("patents").document(applicateNumber)
                .delete()
                .addOnSuccessListener(unused -> {
                    CountDownLatch latch = new CountDownLatch(keywords.size());

                    for (String keyword : keywords) {
                        DocumentReference indexRef = db.collection("inverted_index").document(keyword);
                        indexRef.get().addOnSuccessListener(snapshot -> {
                            if (snapshot.exists() && snapshot.contains("doc_ids")) {
                                List<String> docIds = (List<String>) snapshot.get("doc_ids");
                                if (docIds.contains(applicateNumber)) {
                                    docIds.remove(applicateNumber);
                                    Map<String, Object> updated = new HashMap<>();
                                    updated.put("doc_ids", docIds);
                                    // Use merge to avoid overwriting unrelated fields
                                    indexRef.set(updated, SetOptions.merge());
                                }
                            }
                        }).addOnCompleteListener(task -> latch.countDown());
                    }

                    // Wait for all deletions to complete
                    new Thread(() -> {
                        try {
                            latch.await();
                            Log.d("Delete", "Patent and inverted index entries deleted successfully.");
                        } catch (InterruptedException e) {
                            Log.e("Delete", "Index cleanup interrupted.", e);
                        }
                    }).start();
                })
                .addOnFailureListener(e -> Log.e("Delete", "Failed to delete patent", e));
    }



    @Test
    public void testUploadPatent_updatesGlobalIndexTree() throws InterruptedException {
        UserDAO dao = new UserDAO();
        MainActivity.globalIndexTree = new InvertedIndexAVLTree();

        User user = new User();
        user.setUsername("hu1@patent.edu");
        user.setRole(UserRole.APPLICANT);

        Patent patent = new Patent("Test AI Rocket Launch", user);
        patent.submit();

        dao.uploadPatent(patent);

        Thread.sleep(2000);

        Set<String> results = MainActivity.globalIndexTree.search("ai");
        assertTrue("Keyword 'ai' should contain the uploaded patent", results.contains(patent.getApplicateNumber()));
    }
}
