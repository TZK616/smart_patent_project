package com.example.smartpatentapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class ApplicantProfile extends AppCompatActivity {

    private User currentUser;
    private UserSession userSession;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_applicant_profile);

        userSession = UserSession.getInstance(getApplicationContext());

        currentUser = userSession.user;

        TextView nameText = findViewById(R.id.ApplicateName);
        ImageView avatarImage = findViewById(R.id.applicationPicture);
        CardView historyCard = findViewById(R.id.applicantPatentList);
        ImageView homeBtn = findViewById(R.id.btn_home);

        avatarImage.setImageResource(R.drawable.profile);

        if (currentUser != null) {
            nameText.setText(currentUser.getUsername());
        }

        historyCard.setOnClickListener(v -> {
            Intent intent = new Intent(ApplicantProfile.this, ApplicantPatentLog.class);
            startActivity(intent);
        });

        homeBtn.setOnClickListener(v -> {
            Intent intent = new Intent(ApplicantProfile.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
    }
}
