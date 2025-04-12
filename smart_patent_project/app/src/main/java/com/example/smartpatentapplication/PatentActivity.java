package com.example.smartpatentapplication;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PatentActivity extends AppCompatActivity {

    private static final String EXTRA_MODE = "EXTRA_MODE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        PatentFormMode mode = getFormModeFromIntent();

        switch (mode) {
            case EDITABLE_VIEW:
                setContentView(R.layout.activity_patent_editable_view);
                break;
            case SUBMITTED_VIEW:
                setContentView(R.layout.activity_patent_submitted_view);
                break;
            case APPROVER_VIEW:
                setContentView(R.layout.activity_patent_approver_view);
                break;
            case PUBLIC_VIEW:
                setContentView(R.layout.activity_patent_public_view);
                break;
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private PatentFormMode getFormModeFromIntent() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(EXTRA_MODE)) {
            try {
                return PatentFormMode.valueOf(intent.getStringExtra(EXTRA_MODE));
            } catch (IllegalArgumentException e) {
                e.printStackTrace(); // fallback
            }
        }
        return PatentFormMode.PUBLIC_VIEW;
    }

}