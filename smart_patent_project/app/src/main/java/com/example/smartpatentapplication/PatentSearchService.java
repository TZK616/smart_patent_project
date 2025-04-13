package com.example.smartpatentapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class PatentSearchService extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_patent_search_service);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // ✅ 1. 找到 RecyclerView
        RecyclerView recyclerView = findViewById(R.id.patent_list);

        // ✅ 2. 创建数据（你之后可以换成真实搜索结果）
        List<PatentCard> cards = new ArrayList<>();
        cards.add(new PatentCard("AI Patent System", "202312345", "Alice"));
        cards.add(new PatentCard("VR Filter Design", "202398811", "Bob"));
        cards.add(new PatentCard("Sustainable Fashion", "202311111", "Carol"));

        // ✅ 3. 设置 Adapter 和布局管理器
        PatentCardAdapter adapter = new PatentCardAdapter(this, cards);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}