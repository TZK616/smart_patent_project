package com.example.smartpatentapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ApplicantPatentLog extends AppCompatActivity {

    private ImageView profileIcon;
    private ImageView homeIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_applicant_patent_log);

        UserSession userSession = UserSession.getInstance(getApplicationContext());
        User user = userSession.user;

        profileIcon = findViewById(R.id.btn_profile);
        homeIcon = findViewById(R.id.btn_home);

        // Connect user profile details after clicking profile picture
        profileIcon.setOnClickListener(v -> {
            Log.d("ApplicantPatentLog", "Launching Applicant Profile...");
            Intent intent = new Intent(ApplicantPatentLog.this, ApplicantProfile.class);
            startActivity(intent);
        });

        // Connect home page after clicking home picture
        homeIcon.setOnClickListener(v -> {
            Log.d("ApplicantPatentLog", "Launching Home Page...");
            Intent intent = new Intent(ApplicantPatentLog.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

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

                    List<Patent> patentHistory = null ;
                    UserSession.getInstance(getApplicationContext()).update();



                    if(user.getRole() == UserRole.APPROVER){
                        patentHistory = patentCaseSeqs.inOrder(PatentStatus.SUBMITTED);
                    } else if(user.getRole() == UserRole.APPLICANT){
                        patentHistory = patentCaseSeqs.inOrder();
                    }

                    //------------------------------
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