package com.example.smartpatentapplication;

import org.junit.Test;
import org.xml.sax.Parser;

import static org.junit.Assert.*;
import java.util.Arrays;
import java.util.List;

public class QueryParserTest {
    private final QueryTokenizer tokenizer = new QueryTokenizer();
    private final QueryParser parser = new QueryParser();

    @Test
    public void testSimpleQueryWithYears(){
        String input = "AI and robotics in 2020 and 2023";
        List<String> tokens = tokenizer.tokenize(input);
        ParsedQuery query = parser.parse(tokens);

        assertEquals(Arrays.asList("ai","robotics"),query.getKeyword());
        assertEquals(Integer.valueOf(2020),query.getStartYear());
        assertEquals(Integer.valueOf(2023),query.getEndYear());
    }

    @Test
    public void testSimpleQueryWithoutYears(){
        String input = "AI and robotics about animals";
        List<String> tokens = tokenizer.tokenize(input);
        ParsedQuery query = parser.parse(tokens);

        assertEquals(Arrays.asList("ai","robotics","about","animals"),query.getKeyword());
        assertNull(query.getStartYear());
        assertNull(query.getEndYear());
    }

    @Test
    public void testSimpleQueryWithStartYear(){
        String input = "AI and robotics before 2020";
        List<String> tokens = tokenizer.tokenize(input);
        ParsedQuery query = parser.parse(tokens);

        assertEquals(Arrays.asList("ai","robotics"),query.getKeyword());
        assertNull(query.getStartYear());
        assertEquals(Integer.valueOf(2019),query.getEndYear());
    }
    @Test
    public void testSingleYear() {
        String input = "machine learning 2021";
        ParsedQuery query = parser.parse(tokenizer.tokenize(input));

        assertEquals(Arrays.asList("machine", "learning"), query.getKeyword());
        assertEquals(Integer.valueOf(2021), query.getStartYear());
        assertEquals(Integer.valueOf(2021), query.getEndYear());
    }

    @Test
    public void testBeforeYear() {
        String input = "AI before 2020";
        ParsedQuery query = parser.parse(tokenizer.tokenize(input));

        assertEquals(List.of("ai"), query.getKeyword());
        assertNull(query.getStartYear());
        assertEquals(Integer.valueOf(2019), query.getEndYear());
    }

    @Test
    public void testAfterYear() {
        String input = "robotics after 2015";
        ParsedQuery query = parser.parse(tokenizer.tokenize(input));

        assertEquals(List.of("robotics"), query.getKeyword());
        assertEquals(Integer.valueOf(2016), query.getStartYear());
        assertNull(query.getEndYear());
    }

    @Test
    public void testFromToRange() {
        String input = "from 2010 to 2020 machine vision";
        ParsedQuery query = parser.parse(tokenizer.tokenize(input));

        assertEquals(Arrays.asList("machine", "vision"), query.getKeyword());
        assertEquals(Integer.valueOf(2010), query.getStartYear());
        assertEquals(Integer.valueOf(2020), query.getEndYear());
    }

    @Test
    public void testYearRangeWithDash() {
        String input = "blockchain 2018-2020";
        ParsedQuery query = parser.parse(tokenizer.tokenize(input));

        assertEquals(List.of("blockchain"), query.getKeyword());
        assertEquals(Integer.valueOf(2018), query.getStartYear());
        assertEquals(Integer.valueOf(2020), query.getEndYear());
    }

    @Test
    public void testSinceAndUntil() {
        String input = "IoT since 2012 until 2016";
        ParsedQuery query = parser.parse(tokenizer.tokenize(input));

        assertEquals(List.of("iot"), query.getKeyword());
        assertEquals(Integer.valueOf(2012), query.getStartYear());
        assertEquals(Integer.valueOf(2016), query.getEndYear());
    }

    @Test
    public void testComplexMixedInput() {
        String input = "A study on AI and ethics before 2019 with results from 2015 to 2018";
        ParsedQuery query = parser.parse(tokenizer.tokenize(input));

        assertEquals(Arrays.asList("study", "ai", "ethics", "results"), query.getKeyword());
        assertEquals(Integer.valueOf(2015), query.getStartYear());
        assertEquals(Integer.valueOf(2018), query.getEndYear()); // from-to overrides before
    }

    @Test
    public void testNoUsefulTokens() {
        String input = "the and but or in on at";
        ParsedQuery query = parser.parse(tokenizer.tokenize(input));

        assertTrue(query.getKeyword().isEmpty());
        assertNull(query.getStartYear());
        assertNull(query.getEndYear());
    }
}
