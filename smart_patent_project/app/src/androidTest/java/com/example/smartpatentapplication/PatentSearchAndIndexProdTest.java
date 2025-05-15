package com.example.smartpatentapplication;

import static org.junit.Assert.*;

import android.util.Log;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@RunWith(AndroidJUnit4.class)
public class PatentSearchAndIndexProdTest {

    private static final String COLLECTION = "inverted_index";
    private static final String TEST_KEYWORD = "testrockettestintegration";
    private static final String TEST_PATENT_ID = "202505141002";

    private static DocumentSnapshot originalSnapshot;
    private static boolean keywordPreExisted;


    @BeforeClass
    public static void backupIfNeeded() throws Exception {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference ref = db.collection(COLLECTION).document(TEST_KEYWORD);
        originalSnapshot = Tasks.await(ref.get(), 5, TimeUnit.SECONDS);
        keywordPreExisted = originalSnapshot.exists();
    }

    @Test
    public void writeIndexAndReload_shouldContainId() throws Exception {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference ref = db.collection(COLLECTION).document(TEST_KEYWORD);

        InvertedIndexFirebaseUpdater.addPatentToIndex(TEST_KEYWORD, TEST_PATENT_ID);

        CountDownLatch latch = new CountDownLatch(1);
        final InvertedIndexAVLTree[] holder = new InvertedIndexAVLTree[1];

        InvertedIndexFirebaseLoader.loadFromFirebase(tree -> {
            holder[0] = tree;
            latch.countDown();
        });
        assertTrue("Loader timeout", latch.await(8, TimeUnit.SECONDS));

        Set<String> ids = holder[0].search(TEST_KEYWORD);
        assertTrue("Freshly written id not found via loader", ids.contains(TEST_PATENT_ID));
    }

    @Test
    public void patentSearch_rankingAndFuzzy() {
        InvertedIndexAVLTree tree = new InvertedIndexAVLTree();
        tree.insert("ai",    "ID1");
        tree.insert("robot", "ID1");
        tree.insert("ai",    "ID2");

        PatentSearch ps = new PatentSearch(tree);
        ParsedQuery q = new ParsedQuery(Arrays.asList("ai","robot"), null, null);
        List<String> res = ps.searchForIds(q, new SearchFilter(), "By Relevance");
        assertEquals("ID1", res.get(0));

        assertTrue(ps.suggestCorrections("ropet").contains("robot"));
    }

    @AfterClass
    public static void rollback() throws Exception {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference ref = db.collection(COLLECTION).document(TEST_KEYWORD);

        if (keywordPreExisted) {
            ref.set(originalSnapshot.getData(), SetOptions.merge())
                    .addOnSuccessListener(v -> Log.d("Rollback", "Keyword restored"));
        } else {
            ref.delete().addOnSuccessListener(v -> Log.d("Rollback", "Temp keyword removed"));
        }
        Tasks.await(ref.get(), 3, TimeUnit.SECONDS);
    }
}
