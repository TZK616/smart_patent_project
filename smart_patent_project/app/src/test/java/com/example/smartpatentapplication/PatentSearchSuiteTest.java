package com.example.smartpatentapplication;

import org.junit.Before;
import org.junit.Test;

import java.util.*;

import static org.junit.Assert.*;

/**
 * Comprehensive Unit Testing (JUnit 4).
 * Override Tokenizer/Parser/AVL inverted index/PatentSearch/SearchFilter
 *
 * @author Zikang Tang
 */
public class PatentSearchSuiteTest {

    private QueryTokenizer tokenizer;
    private QueryParser    parser;
    private InvertedIndexAVLTree indexTree;
    private PatentSearch   search;

    @Before
    public void setUp() {
        tokenizer = new QueryTokenizer();
        parser    = new QueryParser();
        indexTree = new InvertedIndexAVLTree();

        /* Construct a small inverted index：
           network → P1, P2
           neural  → P2
           security→ P3                                          */
        indexTree.insert("network",  "P1");
        indexTree.insert("network",  "P2");
        indexTree.insert("neural",   "P2");
        indexTree.insert("security", "P3");

        search = new PatentSearch(indexTree);
    }

    /* Tokenizer */

    @Test
    public void testSanitizeAndTokenize() {
        String raw = "Network: Security, 2024!";
        List<String> expected = Arrays.asList("network", "security", "2024");
        assertEquals(expected, tokenizer.tokenize(raw));
    }

    /* Parser */

    @Test
    public void testParserExtractsYearsAndKeywords() {
        List<String> tokens = Arrays.asList("Network", "from", "2010", "to", "2022");
        ParsedQuery pq = parser.parse(tokens);

        assertEquals(Collections.singletonList("network"), pq.getKeyword());
        assertEquals(Integer.valueOf(2010), pq.getStartYear());
        assertEquals(Integer.valueOf(2022), pq.getEndYear());
    }

    /* AVL basic features */

    @Test
    public void testAVLInsertAndSearch() {
        assertTrue(indexTree.search("network").containsAll(Arrays.asList("P1", "P2")));
        assertTrue(indexTree.search("neural").contains("P2"));
        assertTrue(indexTree.search("unknown").isEmpty());
    }

    @Test
    public void testGetAllKeywords() {
        Set<String> kws = new HashSet<>(Arrays.asList(indexTree.getAllKeywords()));
        assertEquals(new HashSet<>(Arrays.asList("network", "neural", "security")), kws);
    }

    /* PatentSearch */

    @Test
    public void testSearchRelevanceRanking() {
        ParsedQuery pq = new ParsedQuery(Arrays.asList("network", "neural"), null, null);
        List<String> ids = search.searchForIds(pq, new SearchFilter(), "By Relevance");

        assertFalse(ids.isEmpty());
        assertEquals("P2", ids.get(0));
    }

    @Test
    public void testLevenshteinAndSuggestion() {
        assertEquals(2, search.levenshteinDistance("network", "netwrok"));

        List<String> suggestion = search.suggestCorrections("netwrok");
        assertEquals(Collections.singletonList("network"), suggestion);
    }

    /* SearchFilter */

    @Test
    public void testSearchFilterSetGetYears() {
        SearchFilter filter = new SearchFilter();
        List<Integer> years = Arrays.asList(2020, 2021);
        filter.setYears(years);

        assertEquals(years, filter.getYears());
    }
}
