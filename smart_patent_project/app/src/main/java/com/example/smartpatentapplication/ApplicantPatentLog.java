package com.example.smartpatentapplication;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ApplicantPatentLog extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        UserSession userSession = UserSession.getInstance(getApplicationContext());
        User user = userSession.user;

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_applicant_patent_log);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            Log.d("ApplicantPatentLog", "user: " + user.getUsername());
            if (user != null) {
                Toast.makeText(ApplicantPatentLog.this, "Read user patent history", Toast.LENGTH_SHORT).show();
                AVLTree patentCaseSeqs = user.getCaseSeqs();
                Log.d("ApplicantPatentLog", "case seqs: " + patentCaseSeqs);
                RecyclerView patentList = findViewById(R.id.patent_list);
                patentList.setLayoutManager(new LinearLayoutManager(this));
                if (patentCaseSeqs != null) {
                    List<Patent> patentHistory = patentCaseSeqs.inOrder();
                    Log.d("ApplicantPatentLog", "Patent list size: " + patentHistory.size());

                    PatentLogAdapter adapter = new PatentLogAdapter(this, patentHistory);
                    patentList.setAdapter(adapter);
                    Log.d("ApplicantPatentLog", "RecyclerView adapter set");

                }
            }
            return insets;
        });
    }
}