package com.example.smartpatentapplication;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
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
import java.util.LinkedHashMap;
import java.util.List;

public class ApplicantPatentLog extends AppCompatActivity {

    private ImageView profileIcon;
    private ImageView homeIcon;
    private RecyclerView patentList;
    private PatentLogAdapter adapter;

    private final Handler refreshHandler = new Handler(Looper.getMainLooper());
    private Runnable refreshRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_applicant_patent_log);

        profileIcon = findViewById(R.id.btn_profile);
        homeIcon    = findViewById(R.id.btn_home);
        patentList  = findViewById(R.id.patent_list);

        if (patentList == null) {
            Toast.makeText(this, "lack: RecyclerView", Toast.LENGTH_LONG).show();
            return;
        }
        patentList.setLayoutManager(new LinearLayoutManager(this));

        profileIcon.setOnClickListener(v ->
                startActivity(new Intent(this, ApplicantProfile.class)));

        homeIcon.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshHandler.removeCallbacksAndMessages(null);
        refreshPatentList();                              //
        refreshRunnable = () -> {
            Log.d("ApplicantPatentLog", "update");
            refreshPatentList();
            refreshHandler.postDelayed(refreshRunnable, 3*60*1000);
        };
        refreshHandler.postDelayed(refreshRunnable, 3*60*1000);
    }

    @Override
    protected void onPause() {
        super.onPause();
        refreshHandler.removeCallbacks(refreshRunnable);
    }

    private void refreshPatentList() {
        Log.d("ApplicantPatentLog", "update...");

        // 可选：如需避免被服务器数据覆盖，注释掉 update()
        UserSession.getInstance(getApplicationContext()).update(() -> {
            runOnUiThread(() -> {
                UserSession session = UserSession.getInstance(getApplicationContext());
                User user = session.user;

                if (user == null) {
                    Toast.makeText(this, "null", Toast.LENGTH_SHORT).show();
                    return;
                }

                AVLTree tree = user.getCaseSeqs();
                List<Patent> listFromTree;

                if (tree == null) {
                    listFromTree = new ArrayList<>();
                } else if (user.getRole() == UserRole.APPROVER) {
                    listFromTree = new ArrayList<>(tree.inOrder(PatentStatus.SUBMITTED));
                } else {
                    listFromTree = new ArrayList<>(tree.inOrder());
                }

                List<Patent> peList = session.getPElist();
                if (peList == null) peList = new ArrayList<>();


                List<Patent> finalList;
                if (user.getRole() == UserRole.APPROVER) {
                    LinkedHashMap<String, Patent> map = new LinkedHashMap<>();
                    for (Patent p : listFromTree) {
                        map.put(p.getTitle() + p.getApplicant().getUsername(), p);
                    }
                    for (Patent p : peList) {
                        map.put(p.getTitle() + p.getApplicant().getUsername(), p);
                    }
                    finalList = new ArrayList<>(map.values());
                } else {
                    finalList = new ArrayList<>(listFromTree);
                }
                ;
                updateAdapter(finalList);
            });
        });
    }

    private void updateAdapter(List<Patent> data) {
        if (adapter == null) {
            adapter = new PatentLogAdapter(this, data);
            patentList.setAdapter(adapter);
        } else {
            adapter.updateData(data); // notifyDataSetChanged()
        }
    }
}
