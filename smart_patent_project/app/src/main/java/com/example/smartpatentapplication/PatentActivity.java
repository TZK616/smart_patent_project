package com.example.smartpatentapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class PatentActivity extends AppCompatActivity {

    private static final String EXTRA_MODE = "EXTRA_MODE";
    private static final String EXTRA_TITLE = "EXTRA_TITLE";
    private static final String EXTRA_APPLICANT = "EXTRA_APPLICANT";
    private static final String EXTRA_USERNAME = "LOGGED_IN_USERNAME";

    private Patent currentPatent;
    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_patent_form_view);

        PatentFormMode mode = getFormModeFromIntent();

        if (mode != PatentFormMode.PUBLIC_VIEW) {
            String username = getIntent().getStringExtra(EXTRA_USERNAME);
            Log.d("DEBUG", "Received username from Intent: " + username);
            System.out.println("Received username from Intent: " + username);
            if (username != null) {
                currentUser = loadUserFromJson(username);
                Log.d("DEBUG", "Loaded user: " + (currentUser == null ? "null" : currentUser.getUsername()));
            } else {
                Toast.makeText(this, "No logged in user", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }
        }

        showOnly(mode);

        switch (mode) {
            case EDITABLE_VIEW:
                setupEditableView();
                break;
            case SUBMITTED_VIEW:
                setupSubmittedView();
                break;
            case APPROVER_VIEW:
                setupApproverView();
                break;
            case PUBLIC_VIEW:
            default:
                setupPublicView();
                break;
        }

        ImageView homeBtn = findViewById(getHomeButtonId(mode));
        if (homeBtn != null) {
            homeBtn.setOnClickListener(v -> {
                Intent intent = new Intent(PatentActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            });
        }
    }

    private void showOnly(PatentFormMode mode) {
        findViewById(R.id.layout_editable).setVisibility(mode == PatentFormMode.EDITABLE_VIEW ? View.VISIBLE : View.GONE);
        findViewById(R.id.layout_submitted).setVisibility(mode == PatentFormMode.SUBMITTED_VIEW ? View.VISIBLE : View.GONE);
        findViewById(R.id.layout_approver).setVisibility(mode == PatentFormMode.APPROVER_VIEW ? View.VISIBLE : View.GONE);
        findViewById(R.id.layout_public).setVisibility(mode == PatentFormMode.PUBLIC_VIEW ? View.VISIBLE : View.GONE);
    }

    private int getHomeButtonId(PatentFormMode mode) {
        switch (mode) {
            case EDITABLE_VIEW:
                return R.id.btn_home_editable;
            case SUBMITTED_VIEW:
                return R.id.btn_home_submitted;
            case APPROVER_VIEW:
                return R.id.btn_home_approver;
            case PUBLIC_VIEW:
            default:
                return R.id.btn_home_public;
        }
    }

    private void setupEditableView() {
        TextView applicantText = findViewById(R.id.input_applicant_editable);
        EditText titleInput = findViewById(R.id.input_title_editable);
        MaterialButton submitBtn = findViewById(R.id.btn_submit_editable);
        ImageView profileIcon = findViewById(R.id.btn_profile_editable);

        if (currentUser != null) {
            Log.d("UIUpdate", "Setting applicant text to: " + currentUser.getUsername());
            applicantText.setText(currentUser.getUsername());
        } else {
            Log.d("UIUpdate", "currentUser is null, cannot set applicant text");
        }

        profileIcon.setOnClickListener(v -> {
            Intent intent = new Intent(PatentActivity.this, ApplicantProfile.class);
            startActivity(intent);
        });

        submitBtn.setOnClickListener(v -> {
            String title = titleInput.getText().toString().trim();
            if (title.isEmpty()) {
                Toast.makeText(this, "Please input title", Toast.LENGTH_SHORT).show();
                return;
            }
            currentPatent = new Patent(title, currentUser);
            currentPatent.submit();
            Toast.makeText(this, "Submitted!", Toast.LENGTH_SHORT).show();
            switchToMode(PatentFormMode.SUBMITTED_VIEW);
        });
    }

    private void setupSubmittedView() {
        TextView applicantView = findViewById(R.id.input_applicant_submitted);
        TextView titleView = findViewById(R.id.input_title_submitted);
        ImageView profileIcon = findViewById(R.id.btn_profile_submitted);

        Intent intent = getIntent();
        String title = intent.getStringExtra(EXTRA_TITLE);
        String applicant = intent.getStringExtra(EXTRA_APPLICANT);
        applicantView.setText(applicant);
        titleView.setText(title);

        profileIcon.setOnClickListener(v -> {
            Intent submittedIntent = new Intent(PatentActivity.this, ApplicantProfile.class);
            startActivity(submittedIntent);
        });

        currentPatent = new Patent(title, new User(applicant, UserRole.APPLICANT));
        currentPatent.submit();

        MaterialButton withdrawBtn = findViewById(R.id.btn_withdraw_submitted);
        withdrawBtn.setOnClickListener(v -> {
            if (currentPatent != null && currentPatent.canWithdraw(currentUser)) {
                currentPatent.withdraw();
                Toast.makeText(this, "Withdrawn", Toast.LENGTH_SHORT).show();
                switchToMode(PatentFormMode.PUBLIC_VIEW);
            } else {
                Toast.makeText(this, "Cannot withdraw", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupApproverView() {
        TextView applicantView = findViewById(R.id.input_applicant_approver);
        TextView titleView = findViewById(R.id.input_title_approver);
        ImageView profileIcon = findViewById(R.id.btn_profile_approver);

        MaterialButton approveBtn = findViewById(R.id.btn_approve_approver);
        MaterialButton rejectBtn = findViewById(R.id.btn_reject_approver);

        Intent intent = getIntent();
        String title = intent.getStringExtra(EXTRA_TITLE);
        String applicant = intent.getStringExtra(EXTRA_APPLICANT);
        applicantView.setText(applicant);
        titleView.setText(title);

        profileIcon.setOnClickListener(v -> {
            Intent approvedIntent = new Intent(PatentActivity.this, ApplicantProfile.class);
            startActivity(approvedIntent);
        });

        currentPatent = new Patent(title, new User(applicant, UserRole.APPLICANT));

        approveBtn.setOnClickListener(v -> {
            currentPatent.setApprover(currentUser);
            currentPatent.approve(currentUser);
            Toast.makeText(this, "Approved", Toast.LENGTH_SHORT).show();
            switchToMode(PatentFormMode.PUBLIC_VIEW);
        });

        rejectBtn.setOnClickListener(v -> {
            currentPatent.setApprover(currentUser);
            currentPatent.reject(currentUser);
            Toast.makeText(this, "Rejected", Toast.LENGTH_SHORT).show();
            switchToMode(PatentFormMode.PUBLIC_VIEW);
        });
    }

    private void setupPublicView() {
        TextView applicantView = findViewById(R.id.input_applicant_public);
        TextView titleView = findViewById(R.id.input_title_public);
        ImageView profileIcon = findViewById(R.id.btn_profile_public);

        Intent intent = getIntent();
        String title = intent.getStringExtra(EXTRA_TITLE);
        String applicant = intent.getStringExtra(EXTRA_APPLICANT);

        profileIcon.setOnClickListener(v -> {
            Intent publicIntent = new Intent(PatentActivity.this, ApplicantProfile.class);
            startActivity(publicIntent);
        });

        applicantView.setText(applicant);
        titleView.setText(title);
    }

    private PatentFormMode getFormModeFromIntent() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(EXTRA_MODE)) {
            try {
                return PatentFormMode.valueOf(intent.getStringExtra(EXTRA_MODE));
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
        }
        return PatentFormMode.PUBLIC_VIEW;
    }

    private void switchToMode(PatentFormMode newMode) {
        Intent intent = new Intent(this, PatentActivity.class);
        intent.putExtra(EXTRA_MODE, newMode.name());
        if (currentPatent != null) {
            intent.putExtra(EXTRA_TITLE, currentPatent.getTitle());
            intent.putExtra(EXTRA_APPLICANT, currentPatent.getApplicant().getUsername());
            intent.putExtra(EXTRA_USERNAME, currentUser != null ? currentUser.getUsername() : "");
        }
        startActivity(intent);
        finish();
    }

    private User loadUserFromJson(String username) {
        try {
            InputStream is = getAssets().open("user_data.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);

            JSONArray users = new JSONArray(json);
            String trimmedInputUsername = username.trim();
            Log.d("DEBUG", "Looking for user: [" + trimmedInputUsername + "]");

            for (int i = 0; i < users.length(); i++) {
                JSONObject obj = users.getJSONObject(i);
                String jsonUsername = obj.getString("username").trim();
                Log.d("DEBUG", "Checking JSON username: [" + jsonUsername + "]");

                if (jsonUsername.equals(trimmedInputUsername)) {
                    UserRole role = obj.getString("role").equalsIgnoreCase("approver") ? UserRole.APPROVER : UserRole.APPLICANT;
                    return new User(obj.getString("username"), role);
                }
            }
            Toast.makeText(this, "No matching user found in JSON", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}


//package com.example.smartpatentapplication;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.widget.EditText;
//import android.widget.Toast;
//import android.widget.ImageView;
//
//import com.google.android.material.button.MaterialButton;
//
//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//import android.widget.TextView;
//
//public class PatentActivity extends AppCompatActivity {
//
//    private static final String EXTRA_MODE = "EXTRA_MODE";
//
//    //Test purpose, delete later
//    private static final String EXTRA_TITLE = "EXTRA_TITLE";
//    private static final String EXTRA_APPLICANT = "EXTRA_APPLICANT";
//    //Test coding ends here
//
//    private Patent currentPatent;
//    private User currentUser;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//
//        PatentFormMode mode = getFormModeFromIntent();
//
//        // Needs to wait for UserSession's logic
//        // currentUser = UserSession.getLoggedInUser();
//
//        // Creates a new user just for test purposes, should be deleted once UserSession is ready
//        currentUser = new User();
//        currentUser.setUsername("Hannah");
//        currentUser.setRole(UserRole.APPLICANT);
//        // Creates a new user just for test purposes, should be deleted once UserSession is ready, ends here
//
//        switch (mode) {
//            case EDITABLE_VIEW:
//                setContentView(R.layout.activity_patent_editable_view);
//
//                EditText applicantInput = findViewById(R.id.input_applicant);
//                EditText titleInput = findViewById(R.id.input_title);
//                MaterialButton submitBtn = findViewById(R.id.btn_submit);
//
//                submitBtn.setOnClickListener(v -> {
//                    String applicant = applicantInput.getText().toString().trim();
//                    String title = titleInput.getText().toString().trim();
//
//                    if (applicant.isEmpty() || title.isEmpty()) {
//                        Toast.makeText(this, "Form is incomplete.", Toast.LENGTH_SHORT).show();
//                        return;
//                    }
//
//                    //Unsure whether applicant could be different from username?
//                    currentUser.setUsername(applicant);
//                    //unsure ends here
//
//                    currentPatent = new Patent(title, currentUser);
//                    currentPatent.submit();
//
//                    Toast.makeText(this, "Submission successful!", Toast.LENGTH_SHORT).show();
//                    switchToMode(PatentFormMode.SUBMITTED_VIEW);
//                });
//                break;
//
//            case SUBMITTED_VIEW:
//                setContentView(R.layout.activity_patent_submitted_view);
//
//                //Test purpose coding starts here
//                Intent intent = getIntent();
//                String title = intent.getStringExtra(EXTRA_TITLE);
//                String applicant = intent.getStringExtra(EXTRA_APPLICANT);
//                currentUser.setUsername(applicant);
//                TextView titleView = findViewById(R.id.input_title);
//                TextView applicantView = findViewById(R.id.input_applicant);
//                titleView.setText(title);
//                applicantView.setText(applicant);
//                currentPatent = new Patent(title, currentUser);
//                currentPatent.submit();
//                //Test purpose coding ends here
//
//                MaterialButton withdrawBtn = findViewById(R.id.btn_withdraw);
//                withdrawBtn.setOnClickListener(v -> {
//                    if (currentPatent != null && currentPatent.canWithdraw(currentUser)) {
//                        currentPatent.withdraw();
//                        Toast.makeText(this, "Withdrawn successfully.", Toast.LENGTH_SHORT).show();
//                        switchToMode(PatentFormMode.PUBLIC_VIEW);
//                    } else {
//                        Toast.makeText(this, "Cannot withdraw.", Toast.LENGTH_SHORT).show();
//                    }
//                });
//                break;
//
//            case APPROVER_VIEW:
//                setContentView(R.layout.activity_patent_approver_view);
//
//                MaterialButton approveBtn = findViewById(R.id.btn_approve);
//                MaterialButton rejectBtn = findViewById(R.id.btn_reject);
//
//                approveBtn.setOnClickListener(v -> {
//                    if (currentPatent != null) {
//                        currentPatent.setApprover(currentUser);
//                        currentPatent.approve(currentUser);
//                        Toast.makeText(this, "Approved.", Toast.LENGTH_SHORT).show();
//                        switchToMode(PatentFormMode.PUBLIC_VIEW);
//                    }
//                });
//
//                rejectBtn.setOnClickListener(v -> {
//                    if (currentPatent != null) {
//                        currentPatent.setApprover(currentUser);
//                        currentPatent.reject(currentUser);
//                        Toast.makeText(this, "Rejected.", Toast.LENGTH_SHORT).show();
//                        switchToMode(PatentFormMode.PUBLIC_VIEW);
//                    }
//                });
//                break;
//
//            case PUBLIC_VIEW:
//            default:
//                setContentView(R.layout.activity_patent_public_view);
//
//                //Test purpose coding starts here
//                Intent pubIntent = getIntent();
//                String pubTitle = pubIntent.getStringExtra(EXTRA_TITLE);
//                String pubApplicant = pubIntent.getStringExtra(EXTRA_APPLICANT);
//                TextView pubTitleView = findViewById(R.id.input_title);
//                TextView pubApplicantView = findViewById(R.id.input_applicant);
//                if (pubTitle != null) pubTitleView.setText(pubTitle);
//                if (pubApplicant != null) pubApplicantView.setText(pubApplicant);
//                //Test purpose coding ends here
//
//                break;
//        }
//
//        ImageView homeBtn = findViewById(R.id.btn_home);
//        homeBtn.setOnClickListener(v -> {
//            Intent intent = new Intent(PatentActivity.this, MainActivity.class);
//            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
//            startActivity(intent);
//            finish();
//        });
//
////        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
////            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
////            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
////            return insets;
////        });
//    }
//
//    private PatentFormMode getFormModeFromIntent() {
//        Intent intent = getIntent();
//        if (intent != null && intent.hasExtra(EXTRA_MODE)) {
//            try {
//                return PatentFormMode.valueOf(intent.getStringExtra(EXTRA_MODE));
//            } catch (IllegalArgumentException e) {
//                e.printStackTrace();
//            }
//        }
//        return PatentFormMode.PUBLIC_VIEW;
//    }
//
//    private void switchToMode(PatentFormMode newMode) {
//        Intent intent = new Intent(this, PatentActivity.class);
//        intent.putExtra(EXTRA_MODE, newMode.name());
//
//        //Test purpose coding starts here
//        if (currentPatent != null) {
//            intent.putExtra(EXTRA_TITLE, currentPatent.getTitle());
//            String applicantUsername = currentPatent.getApplicant().getUsername();
//            intent.putExtra(EXTRA_APPLICANT, applicantUsername);
//        }
//        //Test purpose coding ends here
//
//        startActivity(intent);
//        finish();
//    }
//}
//
