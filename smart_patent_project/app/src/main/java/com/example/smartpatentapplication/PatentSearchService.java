/**
 * PatentSearchService.java
 *
 * Author: Zikang Tang (u7873868)
 *
 * This class defines an Android Activity that serves as the frontend interface for patent searching.
 * Users can input keywords, apply filters (e.g., publication year), choose sorting methods,
 * and receive suggestions if no matches are found.
 *
 * Features:
 * - Loads an inverted index tree from memory.
 * - Tokenizes and parses user queries.
 * - Filters and sorts search results from Firebase.
 * - Supports fuzzy search with spelling correction (Levenshtein distance).
 * - Displays patent results via a RecyclerView with custom cards.
 */
package com.example.smartpatentapplication;

/**
 * Creates patent search service for the app.
 *
 * @author Zikang Tang, Wenyu Dai
 */

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class PatentSearchService extends AppCompatActivity {

    private PatentSearch patentSearch;
    private QueryTokenizer queryTokenizer;
    private QueryParser queryParser;
    private PatentCardAdapter adapter;
    private ImageView homeBtn;
    private List<PatentCard> cards = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_patent_search_service);

        // click home button to go back to home page
        homeBtn = findViewById(R.id.btn_home);
        homeBtn.setOnClickListener(v -> {
            Intent intent = new Intent(PatentSearchService.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        // !!!!!
        InvertedIndexAVLTree indexTree = MainActivity.globalIndexTree;


        //patentSearch = new PatentSearch(indexTree, patentMap);
        patentSearch = new PatentSearch(indexTree);
        queryTokenizer = new QueryTokenizer();
        queryParser = new QueryParser();

        //  find RecyclerView
        RecyclerView recyclerView = findViewById(R.id.patent_list);
        adapter = new PatentCardAdapter(this, cards);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        //  load data


        TextInputEditText queryInput = findViewById(R.id.textInputEditText);
        Spinner spinnerSort = findViewById(R.id.spinner);         // sort: "By Time" or "By Relevance"

        String[] sortOptions = {"By Time", "By Relevance"};
        ArrayAdapter<String> sortAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, sortOptions);
        sortAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(sortAdapter);

        spinnerSort.setSelection(1);

        Spinner spinnerStartYear = findViewById(R.id.spinner2);

        int currentYear = Calendar.getInstance().get(Calendar.YEAR);

        // Suppose we start from 2000 to the current year
        List<String> yearList = new ArrayList<>();
        for (int year = 2000; year <= currentYear; year++) {
            yearList.add(String.valueOf(year));
        }
        yearList.add(0, "Select Year");

        // Create an Adapter
        ArrayAdapter<String> yearAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, yearList);
        yearAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStartYear.setAdapter(yearAdapter);
        spinnerStartYear.setSelection(0);

        Button searchButton = findViewById(R.id.button);


        searchButton.setOnClickListener(v -> {
            Log.d("PatentSearch", "Search button clicked");
            // get search string
            String rawQuery = queryInput.getText().toString().trim();
            Log.d("PatentSearch", "Raw query: " + rawQuery);

            if (rawQuery.isEmpty()) {
                cards.clear();
                adapter.notifyDataSetChanged();
                Toast.makeText(this, "Please enter the key words before searching", Toast.LENGTH_SHORT).show();
                return;
            }

            // tokenize + parse
            List<String> tokens = queryTokenizer.tokenize(rawQuery);
            Log.d("PatentSearch", "Tokens: " + tokens);
            ParsedQuery parsedQuery = queryParser.parse(tokens);
            Log.d("PatentSearch", "Parsed query: " + parsedQuery);

            // get start year
            Integer startYear = null;
            String selectedYear = spinnerStartYear.getSelectedItem().toString();
            if (!selectedYear.equals("Select Year")) {
                try {
                    startYear = Integer.parseInt(selectedYear);
                } catch (NumberFormatException e) {
                    Log.e("PatentSearch", "Invalid year selected: " + selectedYear);
                }
            }

            // get sort way
            String sortType = spinnerSort.getSelectedItem().toString();  // "By Time" or "By Relevance"

            // build SearchFilter
            SearchFilter filter = new SearchFilter();

            if (!"Select Year".equals(selectedYear)) {
                try {
                    startYear = Integer.parseInt(selectedYear);
                    parsedQuery.setStartYear(startYear);
                    parsedQuery.setEndYear(Calendar.getInstance().get(Calendar.YEAR));

                    List<Integer> years = new ArrayList<>();
                    for (int y = startYear; y <= parsedQuery.getEndYear(); y++) {
                        years.add(y);
                    }
                    filter.setYears(years);
                } catch (NumberFormatException e) {
                    Log.e("PatentSearch", "Invalid year selected: " + selectedYear);
                }
            } else {
                parsedQuery.setStartYear(null);
                parsedQuery.setEndYear(null);
                filter.setYears(new ArrayList<>());
            }

            cards.clear();
            // search
            List<String> matchedIds = patentSearch.searchForIds(parsedQuery, filter, sortType);
            Log.d("PatentSearch", "Matched patent IDs: " + matchedIds);

            if (matchedIds == null || matchedIds.isEmpty()) {
                Log.d("PatentSearch", "No matches found.");
                List<String> suggestions = patentSearch.suggestCorrections(rawQuery);
                if (!suggestions.isEmpty()) {
                    String suggestedQuery = String.join(" ", suggestions);
                    Toast.makeText(this, "No results. Did you mean: " + suggestedQuery + "?", Toast.LENGTH_LONG).show();
                    List<String> fuzzyTokens = queryTokenizer.tokenize(suggestedQuery);
                    ParsedQuery fuzzyParsedQuery = queryParser.parse(fuzzyTokens);
                    List<String> fuzzyMatchedIds = patentSearch.searchForIds(fuzzyParsedQuery, filter, sortType);
                    Log.d("PatentSearch", "Fuzzy matched patent IDs: " + fuzzyMatchedIds);
                    matchedIds = fuzzyMatchedIds;  
                } else {
                    Toast.makeText(this, "No matching patents found even with Fuzzy search", Toast.LENGTH_SHORT).show();
                }
            }

            FirebasePatentDAO.getPatentsByIds(matchedIds, patents -> {
                Log.d("PatentSearch", "Firebase returned " + patents.size() + " patents");
                // select useful patents
                List<Patent> filtered = new ArrayList<>();
                for (Patent p : patents) {
                    if (p.getApproveDate() != null && filter.matches(p)) {
                        filtered.add(p);
                    }
                }

                // sort
                if ("By Time".equalsIgnoreCase(sortType)) {
                    filtered.sort((a, b) -> b.getApproveDate().compareTo(a.getApproveDate())); // by time dsc
                }

                for (Patent p : filtered) {
                    Log.d("PatentSearch", "Adding card for: " + p.getTitle());
                    cards.add(new PatentCard(
                            p.getTitle(),
                            p.getApplicateNumber(),
                            p.getApplicant().getUsername(),
                            p.getApproveDate()

                    ));
                }
                Log.d("PatentSearch", "Total cards in list: " + cards.size());
                adapter.notifyDataSetChanged();
            });


        });

        // initially add 20 newest patents
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("patents")
                .orderBy("Application Date", Query.Direction.DESCENDING)
                .limit(20)
                .get()
                .addOnSuccessListener(snapshot -> {
                    List<PatentCard> initialCards = new ArrayList<>();
                    for (DocumentSnapshot doc : snapshot) {
                        Patent p = FirebasePatentDAO.parsePatentFromDoc(doc);
                        if (p != null && p.getApproveDate() != null) {
                            initialCards.add(new PatentCard(
                                    p.getTitle(),
                                    p.getApplicateNumber(),
                                    p.getApplicant().getUsername(),
                                    p.getApproveDate()
                            ));
                        }
                    }
                    cards.clear();
                    cards.addAll(initialCards);
                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> Log.e("PatentSearch", "Failed to load default list", e));


    }
}