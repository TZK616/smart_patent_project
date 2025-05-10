package com.example.smartpatentapplication;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.firebase.auth.FirebaseAuth;

public class ApplicantProfile extends AppCompatActivity {

    private User currentUser;
    private UserSession userSession;
    private TextView nameText;
    private TextView addressText;
    private CardView historyCard;
    private ImageView homeBtn;
    private CardView logoutBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_applicant_profile);

        userSession = UserSession.getInstance(getApplicationContext());

        currentUser = userSession.user;

        nameText = findViewById(R.id.ApplicateName);
        addressText = findViewById(R.id.addressText);
        historyCard = findViewById(R.id.applicantPatentList);
        homeBtn = findViewById(R.id.btn_home);
        logoutBtn = findViewById(R.id.btn_logout);

        if (currentUser != null) {
            nameText.setText(currentUser.getUsername());
            String address = "Address: \n" + currentUser.getAddress();
            SpannableString spannableAddress = new SpannableString(address);
            int start = address.indexOf("Address");
            int end = start + "Address".length();

            spannableAddress.setSpan(
                    new StyleSpan(Typeface.BOLD),
                    start,
                    end,
                    spannableAddress.SPAN_EXCLUSIVE_EXCLUSIVE
            );

            addressText.setText(spannableAddress);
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

        logoutBtn.setOnClickListener(v -> {
            Intent intent = new Intent(ApplicantProfile.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            FirebaseAuth.getInstance().signOut();
            userSession.logout();
            Toast.makeText(this, "Successful logout!", Toast.LENGTH_SHORT).show();
            startActivity(intent);
        });

    }
}
