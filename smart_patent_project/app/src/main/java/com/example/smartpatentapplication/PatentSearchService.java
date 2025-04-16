package com.example.smartpatentapplication;

import static android.text.util.Rfc822Tokenizer.tokenize;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

public class PatentSearchService extends AppCompatActivity {

    private PatentSearch patentSearch;
    private QueryTokenizer queryTokenizer;
    private QueryParser queryParser;
    private PatentCardAdapter adapter; //

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // !!!!!
        //InvertedIndexAVLTree indexTree = new InvertedIndexAVLTree();
        InvertedIndexAVLTree indexTree = MainActivity.globalIndexTree;

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_patent_search_service);

        Map<String, Patent> patentMap = PatentDataLoader.loadPatentDatabase(getApplicationContext());

        patentSearch = new PatentSearch(indexTree, patentMap);
        queryTokenizer = new QueryTokenizer();
        queryParser = new QueryParser();

        List<Patent> defaultList = new ArrayList<>(patentMap.values());

        defaultList.sort((a, b) -> {
            if (a.getApproveDate() == null || b.getApproveDate() == null) return 0;
            return b.getApproveDate().compareTo(a.getApproveDate());
        });

        defaultList = defaultList.subList(0, Math.min(20, defaultList.size()));

        List<PatentCard> cards = new ArrayList<>();

        cards.clear();
        for (Patent p : defaultList) {
            cards.add(new PatentCard(
                    p.getTitle(),
                    p.subDateInLong() + "",
                    p.getApplicant().getUsername()
            ));
        }
        //  1. find RecyclerView
        RecyclerView recyclerView = findViewById(R.id.patent_list);
        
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
        Spinner spinnerSort = findViewById(R.id.spinner);         // sort: "bytime" 或 "byrelevance"
        Spinner spinnerStartYear = findViewById(R.id.spinner2);   // start year: e.g. "2020"
        Button searchButton = findViewById(R.id.button);


        searchButton.setOnClickListener(v -> {
            // 1. get search string
            String rawQuery = queryInput.getText().toString().trim();

            // 2. tokenize + parse
            List<String> tokens = queryTokenizer.tokenize(rawQuery);
            ParsedQuery parsedQuery = queryParser.parse(tokens);

            // 3. get start year
            Integer startYear = null;
            try {
                String selectedYear = spinnerStartYear.getSelectedItem().toString();
                if (!selectedYear.isEmpty()) {
                    startYear = Integer.parseInt(selectedYear);
                }
            } catch (Exception ignored) {}

            // 4. get sort way
            String sortType = spinnerSort.getSelectedItem().toString();  // "时间" 或 "相关性"

            // 5. build SearchFilter
            SearchFilter filter = new SearchFilter();
            if (startYear != null) {
                List<Integer> years = new ArrayList<>();
                for (int y = startYear; y <= Calendar.getInstance().get(Calendar.YEAR); y++) {
                    years.add(y);
                }
                filter.setYears(years);
            }

            // 6. set ParsedQuery startyear
            parsedQuery.setStartYear(startYear);
            parsedQuery.setEndYear(Calendar.getInstance().get(Calendar.YEAR));

            cards.clear();
            // 7.  search
            List<Patent> matched = patentSearch.search(parsedQuery, filter, sortType);

            // 8. build PatentCard list
            for (Patent p : matched) {
                cards.add(new PatentCard(
                        p.getTitle(),
                        p.subDateInLong() + "",                       // 显示申请号（可自定义）
                        p.getApplicant().getUsername()                // 假设 User 有 getUsername()
                ));
            }
            adapter.notifyDataSetChanged();

        });

        // 3. set Adapter
        PatentCardAdapter adapter = new PatentCardAdapter(this, cards);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}