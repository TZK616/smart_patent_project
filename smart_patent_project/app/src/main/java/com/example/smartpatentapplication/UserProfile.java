package com.example.smartpatentapplication;

/**
 * Fetches user profile including their profile information and their patents.
 * For applicants, fetch all historical patents created by this user.
 * For approvers, fetch the patents that pending to be reviewed.
 *
 * @author Wenyu Dai, Tilun Meng
 */

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StyleSpan;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.firebase.auth.FirebaseAuth;

public class UserProfile extends AppCompatActivity {

    private User currentUser;
    private UserSession userSession;
    private TextView nameText;
    private TextView addressText;
    private CardView historyCard;
    private TextView patentListText;
    private ImageView homeBtn;
    private CardView logoutBtn;
    private String approverPatentListText = "Pending Approvals";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_applicant_profile);

        userSession = UserSession.getInstance(getApplicationContext());

        currentUser = userSession.user;

        nameText = findViewById(R.id.ApplicateName);
        addressText = findViewById(R.id.addressText);
        historyCard = findViewById(R.id.applicantPatentList);
        patentListText = findViewById(R.id.patentListText);
        homeBtn = findViewById(R.id.btn_home);
        logoutBtn = findViewById(R.id.btn_logout);

        if (currentUser != null) {
            nameText.setText(currentUser.getUsername());

            // set address
            String address = "Address: \n" + currentUser.getAddress();
            SpannableString spannableAddress = new SpannableString(address);
            int start = address.indexOf("Address");
            int end = start + "Address".length();

            spannableAddress.setSpan(
                    new StyleSpan(Typeface.BOLD),
                    start,
                    end,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            );
            addressText.setText(spannableAddress);

            // set text displayed on patent list card
            if (currentUser.getRole().equals(UserRole.APPROVER)) {
                patentListText.setText(approverPatentListText);
            }
        }

        historyCard.setOnClickListener(v -> {
            Intent intent = new Intent(UserProfile.this, UserPatentLog.class);
            startActivity(intent);
        });

        homeBtn.setOnClickListener(v -> {
            Intent intent = new Intent(UserProfile.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        logoutBtn.setOnClickListener(v -> {
            Intent intent = new Intent(UserProfile.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            FirebaseAuth.getInstance().signOut();
            userSession.logout();
            Toast.makeText(this, "Successful logout!", Toast.LENGTH_SHORT).show();
            startActivity(intent);
        });

    }
}
