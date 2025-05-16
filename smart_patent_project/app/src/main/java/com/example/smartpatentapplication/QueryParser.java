/**
 * QueryParser.java
 *
 * @Author: Zikang Tang (u7873868)
 *
 * This class parses a list of input tokens into a structured ParsedQuery object.
 * It extracts relevant search keywords while identifying possible date ranges
 * (e.g., "after 2010", "2005-2015", "from 2010 to 2020") from user queries.
 */
package com.example.smartpatentapplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class QueryParser {
    private static final Set<String> SKIP_WORDS = new HashSet<>(Arrays.asList(
            "the", "a", "an", "of", "in", "on", "at", "by", "for", "and", "or", "but", "to", "with",
            "before", "after", "from", "since", "until", "in"
    ));
    /**
     * Parses a list of query tokens into a ParsedQuery object, including keyword and year range.
     *
     * @param tokens  A list of words extracted from raw query input.
     * @return A ParsedQuery object containing search keywords and optional start/end years.
     */
    public ParsedQuery parse(List<String> tokens) {
        List<String> keywords = new ArrayList<>();
        Integer startYear = null;
        Integer endYear = null;

        String prevToken = null;
        boolean expectToYear = false;

        for (int i = 0; i < tokens.size(); i++) {
            String token = tokens.get(i).toLowerCase();

            if ("-".equals(token)) {
                prevToken = token;
                continue;
            }

            if (token.matches("\\d{4}")) {
                int year = Integer.parseInt(token);

                if ("before".equals(prevToken)) {
                    endYear = year - 1;
                } else if ("after".equals(prevToken)) {
                    startYear = year + 1;
                } else if ("since".equals(prevToken) || "from".equals(prevToken)) {
                    startYear = year;
                    expectToYear = "from".equals(prevToken);  // look ahead for "to"
                } else if ("until".equals(prevToken)) {
                    endYear = year;
                } else if (expectToYear) {
                    endYear = year;
                    expectToYear = false;
                } else {
                    if (startYear == null || year < startYear) {
                        startYear = year;
                    }
                    if (endYear == null || year > endYear) {
                        endYear = year;
                    }
                }
            } else if (token.matches("\\d{4}-\\d{4}")) {
                String[] years = token.split("-");
                int y1 = Integer.parseInt(years[0]);
                int y2 = Integer.parseInt(years[1]);
                startYear = Math.min(y1, y2);
                endYear = Math.max(y1, y2);
            }else if (!SKIP_WORDS.contains(token) && (!(token.matches("\\d{3}") || token.matches("\\d{2}") || token.matches("\\d{1}")))) {
                keywords.add(token);
            }

            prevToken = token;
        }

        return new ParsedQuery(keywords, startYear, endYear);
    }

}

