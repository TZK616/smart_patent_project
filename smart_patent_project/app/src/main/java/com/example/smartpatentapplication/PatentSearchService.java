package com.example.smartpatentapplication;

import static android.text.util.Rfc822Tokenizer.tokenize;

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
import java.util.Map;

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
        //InvertedIndexAVLTree indexTree = new InvertedIndexAVLTree();
        InvertedIndexAVLTree indexTree = MainActivity.globalIndexTree;

        //Map<String, Patent> patentMap = PatentDataLoader.loadPatentDatabase(getApplicationContext());

        //patentSearch = new PatentSearch(indexTree, patentMap);
        patentSearch = new PatentSearch(indexTree);
        queryTokenizer = new QueryTokenizer();
        queryParser = new QueryParser();

        //show initial state with 20 patents

//        List<Patent> defaultList = new ArrayList<>(patentMap.values());
//
//        defaultList.sort((a, b) -> {
//            if (a.getApproveDate() == null || b.getApproveDate() == null) return 0;
//            return b.getApproveDate().compareTo(a.getApproveDate());
//        });
//
//        defaultList = defaultList.subList(0, Math.min(20, defaultList.size()));
//
//        List<PatentCard> cards = new ArrayList<>();
//
//        cards.clear();
//        for (Patent p : defaultList) {
//            cards.add(new PatentCard(
//                    p.getTitle(),
//                    p.getApplicateNumber(),
//                    p.getApplicant().getUsername()
//            ));
//        }

        //  1. find RecyclerView
        RecyclerView recyclerView = findViewById(R.id.patent_list);
//        List<PatentCard> cards = new ArrayList<>();
        adapter = new PatentCardAdapter(this, cards);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        //  2. load data


        TextInputEditText queryInput = findViewById(R.id.textInputEditText);
        Spinner spinnerSort = findViewById(R.id.spinner);         // sort: "bytime" or "byrelevance"

        String[] sortOptions = {"bytime", "byrelevance"};
        ArrayAdapter<String> sortAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, sortOptions);
        sortAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(sortAdapter);

        spinnerSort.setSelection(1);

        Spinner spinnerStartYear = findViewById(R.id.spinner2);   // start year: e.g. "2020"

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
            // 1. get search string
            String rawQuery = queryInput.getText().toString().trim();
            Log.d("PatentSearch", "Raw query: " + rawQuery);

            // 2. tokenize + parse
            List<String> tokens = queryTokenizer.tokenize(rawQuery);
            Log.d("PatentSearch", "Tokens: " + tokens);
            ParsedQuery parsedQuery = queryParser.parse(tokens);
            Log.d("PatentSearch", "Parsed query: " + parsedQuery);

            // 3. get start year
            Integer startYear = null;
            String selectedYear = spinnerStartYear.getSelectedItem().toString();
            if (!selectedYear.equals("Select Year")) {
                try {
                    startYear = Integer.parseInt(selectedYear);
                } catch (NumberFormatException e) {
                    Log.e("PatentSearch", "Invalid year selected: " + selectedYear);
                }
            }

            // 4. get sort way
            String sortType = spinnerSort.getSelectedItem().toString();  // "bytime" or "byrelevance"

            // 5. build SearchFilter
            SearchFilter filter = new SearchFilter();
//            if (startYear != null) {
//                List<Integer> years = new ArrayList<>();
//                for (int y = startYear; y <= Calendar.getInstance().get(Calendar.YEAR); y++) {
//                    years.add(y);
//                }
//                filter.setYears(years);
//            }
//
//            // 6. set ParsedQuery startyear
//            parsedQuery.setStartYear(startYear);
//            parsedQuery.setEndYear(Calendar.getInstance().get(Calendar.YEAR));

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
                // 这句很关键：清除年份过滤条件
                filter.setYears(new ArrayList<>());
            }

            cards.clear();
            // 7.  search
            List<String> matchedIds = patentSearch.searchForIds(parsedQuery, filter, sortType);
            Log.d("PatentSearch", "Matched patent IDs: " + matchedIds);

            if (matchedIds == null || matchedIds.isEmpty()) {
                Log.d("PatentSearch", "No matches found.");
                List<String> suggestions = patentSearch.suggestCorrections(rawQuery);
                if (!suggestions.isEmpty()) {
                    String suggestedQuery = String.join(" ", suggestions);
                    Toast.makeText(this, "No results. Did you mean: " + suggestedQuery + "?", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(this, "No matching patents found", Toast.LENGTH_SHORT).show();
                }
            }

            FirebasePatentDAO.getPatentsByIds(matchedIds, patents -> {
                Log.d("PatentSearch", "Firebase returned " + patents.size() + " patents");
                // 1. select useful patents
                List<Patent> filtered = new ArrayList<>();
                for (Patent p : patents) {
                    if (p.getApproveDate() != null && filter.matches(p)) {
                        filtered.add(p);
                    }
                }

                // 2. sort
                if ("bytime".equalsIgnoreCase(sortType)) {
                    filtered.sort((a, b) -> b.getApproveDate().compareTo(a.getApproveDate())); // by time dsc
                }

                // 3. build UI cards.
                //for (Patent p : patents) {
                for (Patent p : filtered) {
                    Log.d("PatentSearch", "Adding card for: " + p.getTitle());
                    cards.add(new PatentCard(
                            p.getTitle(),
                            p.getApplicateNumber(),
                            p.getApplicant().getUsername()
                    ));
                }
                Log.d("PatentSearch", "Total cards in list: " + cards.size());
                adapter.notifyDataSetChanged();
            });

//            if (matched.isEmpty()) {
//                Toast.makeText(PatentSearchService.this, "No matching patents found", Toast.LENGTH_SHORT).show();
//            }
//            // 8. build PatentCard list
//            for (Patent p : matched) {
//                cards.add(new PatentCard(
//                        p.getTitle(),
//                        p.getApplicateNumber() ,
//                        p.getApplicant().getUsername()
//                ));
//            }
//            adapter.notifyDataSetChanged();

        });

        //PatentCardAdapter adapter = new PatentCardAdapter(this, cards);
//        adapter = new PatentCardAdapter(this, cards);
//        recyclerView.setLayoutManager(new LinearLayoutManager(this));
//        recyclerView.setAdapter(adapter);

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
                                    p.getApplicant().getUsername()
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