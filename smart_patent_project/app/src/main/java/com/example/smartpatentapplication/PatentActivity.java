package com.example.smartpatentapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;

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

    //Test purpose, delete later
    private static final String EXTRA_TITLE = "EXTRA_TITLE";
    private static final String EXTRA_APPLICANT = "EXTRA_APPLICANT";
    //Test coding ends here

    private Patent currentPatent;
    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        PatentFormMode mode = getFormModeFromIntent();

        // Needs to wait for UserSession's logic
        // currentUser = UserSession.getLoggedInUser();

        // Creates a new user just for test purposes, should be deleted once UserSession is ready
        currentUser = new User();
        currentUser.setUsername("Hannah");
        currentUser.setRole(UserRole.APPLICANT);
        // Creates a new user just for test purposes, should be deleted once UserSession is ready, ends here

        switch (mode) {
            case EDITABLE_VIEW:
                setContentView(R.layout.activity_patent_editable_view);

                EditText applicantInput = findViewById(R.id.input_applicant);
                EditText titleInput = findViewById(R.id.input_title);
                MaterialButton submitBtn = findViewById(R.id.btn_submit);

                submitBtn.setOnClickListener(v -> {
                    String applicant = applicantInput.getText().toString().trim();
                    String title = titleInput.getText().toString().trim();

                    if (applicant.isEmpty() || title.isEmpty()) {
                        Toast.makeText(this, "Form is incomplete.", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    //Unsure whether applicant could be different from username?
                    currentUser.setUsername(applicant);
                    //unsure ends here

                    currentPatent = new Patent(title, currentUser);
                    currentPatent.submit();

                    Toast.makeText(this, "Submission successful!", Toast.LENGTH_SHORT).show();
                    switchToMode(PatentFormMode.SUBMITTED_VIEW);
                });
                break;

            case SUBMITTED_VIEW:
                setContentView(R.layout.activity_patent_submitted_view);

                //Test purpose coding starts here
                Intent intent = getIntent();
                String title = intent.getStringExtra(EXTRA_TITLE);
                String applicant = intent.getStringExtra(EXTRA_APPLICANT);
                currentUser.setUsername(applicant);
                TextView titleView = findViewById(R.id.input_title);
                TextView applicantView = findViewById(R.id.input_applicant);
                titleView.setText(title);
                applicantView.setText(applicant);
                currentPatent = new Patent(title, currentUser);
                currentPatent.submit();
                //Test purpose coding ends here

                MaterialButton withdrawBtn = findViewById(R.id.btn_withdraw);
                withdrawBtn.setOnClickListener(v -> {
                    if (currentPatent != null && currentPatent.canWithdraw(currentUser)) {
                        currentPatent.withdraw();
                        Toast.makeText(this, "Withdrawn successfully.", Toast.LENGTH_SHORT).show();
                        switchToMode(PatentFormMode.PUBLIC_VIEW);
                    } else {
                        Toast.makeText(this, "Cannot withdraw.", Toast.LENGTH_SHORT).show();
                    }
                });
                break;

            case APPROVER_VIEW:
                setContentView(R.layout.activity_patent_approver_view);

                MaterialButton approveBtn = findViewById(R.id.btn_approve);
                MaterialButton rejectBtn = findViewById(R.id.btn_reject);

                approveBtn.setOnClickListener(v -> {
                    if (currentPatent != null) {
                        currentPatent.setApprover(currentUser);
                        currentPatent.approve(currentUser);
                        Toast.makeText(this, "Approved.", Toast.LENGTH_SHORT).show();
                        switchToMode(PatentFormMode.PUBLIC_VIEW);
                    }
                });

                rejectBtn.setOnClickListener(v -> {
                    if (currentPatent != null) {
                        currentPatent.setApprover(currentUser);
                        currentPatent.reject(currentUser);
                        Toast.makeText(this, "Rejected.", Toast.LENGTH_SHORT).show();
                        switchToMode(PatentFormMode.PUBLIC_VIEW);
                    }
                });
                break;

            case PUBLIC_VIEW:
            default:
                setContentView(R.layout.activity_patent_public_view);

                //Test purpose coding starts here
                Intent pubIntent = getIntent();
                String pubTitle = pubIntent.getStringExtra(EXTRA_TITLE);
                String pubApplicant = pubIntent.getStringExtra(EXTRA_APPLICANT);
                TextView pubTitleView = findViewById(R.id.input_title);
                TextView pubApplicantView = findViewById(R.id.input_applicant);
                if (pubTitle != null) pubTitleView.setText(pubTitle);
                if (pubApplicant != null) pubApplicantView.setText(pubApplicant);
                //Test purpose coding ends here

                break;
        }

//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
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

        //Test purpose coding starts here
        if (currentPatent != null) {
            intent.putExtra(EXTRA_TITLE, currentPatent.getTitle());
            String applicantUsername = currentPatent.getApplicant().getUsername();
            intent.putExtra(EXTRA_APPLICANT, applicantUsername);
        }
        //Test purpose coding ends here

        startActivity(intent);
        finish();
    }
}
