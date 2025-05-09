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
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

public class PatentActivity extends AppCompatActivity {

    private static final String EXTRA_MODE = "EXTRA_MODE";
    private static final String EXTRA_TITLE = "EXTRA_TITLE";
    private static final String EXTRA_APPLICANT = "EXTRA_APPLICANT";
    private static final String EXTRA_USERNAME = "LOGGED_IN_USERNAME";
    private static final String EXTRA_DATE = "EXTRA_DATE";

    private Patent currentPatent;
    private User currentUser;

    private PatentFormMode determineViewMode(User user, Patent patent) {
        if (user == null || patent == null) return PatentFormMode.PUBLIC_VIEW;

        boolean isApplicant = user.getUsername().equals(patent.getApplicant().getUsername());
        boolean isApprover = user.getRole() == UserRole.APPROVER;

        switch (patent.getStatus()) {
            case SUBMITTED:
                return isApprover ? PatentFormMode.APPROVER_VIEW
                        : isApplicant ? PatentFormMode.SUBMITTED_VIEW : PatentFormMode.PUBLIC_VIEW;
            case APPROVED:
            case REJECTED:
            case WITHDRAWN:
                return PatentFormMode.PUBLIC_VIEW;
            default:
                return isApplicant ? PatentFormMode.EDITABLE_VIEW : PatentFormMode.PUBLIC_VIEW;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_patent_form_view);

        UserSession userSession = UserSession.getInstance(this);
        currentPatent = userSession.getPatent();

        String username = getIntent().getStringExtra(EXTRA_USERNAME);
        if (username != null) {
            new UserDAO().getUserByUsername(username, user -> {
                if (user != null) {
                    currentUser = user;

                    PatentFormMode mode = getFormModeFromIntent();
                    if (mode == null || mode == PatentFormMode.PUBLIC_VIEW) {
                        mode = determineViewMode(currentUser, currentPatent);
                    }

                    Log.d("PatentActivity", "Resolved view mode: " + mode);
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
                } else {
                    Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show();
                }
            });
        }

        String formattedDate = getIntent().getStringExtra("EXTRA_DATE");
        Log.d("FishDebug", "Received date = " + formattedDate);

        PatentFormMode mode = getFormModeFromIntent();
        if (mode == null || mode == PatentFormMode.PUBLIC_VIEW) {
            mode = determineViewMode(currentUser, currentPatent);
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
            Log.d("FishDebug", "Submit date after submit = " + currentPatent.getSubmitDate());
            Toast.makeText(this, "Submitted!", Toast.LENGTH_SHORT).show();
            new UserDAO().uploadPatent(currentPatent);
            switchToMode(PatentFormMode.SUBMITTED_VIEW);
        });
    }

    private void setupSubmittedView() {
        TextView applicantView = findViewById(R.id.input_applicant_submitted);
        TextView titleView = findViewById(R.id.input_title_submitted);
        TextView dateView = findViewById(R.id.input_date_submitted);
        ImageView profileIcon = findViewById(R.id.btn_profile_submitted);

        UserSession userSession = UserSession.getInstance(this);
        currentPatent = userSession.getPatent();
        currentUser = this.currentUser != null ? currentUser : userSession.user;

        Log.d("PatentDebug", "currentPatent = " + currentPatent);
        if (currentPatent != null) {
            Log.d("PatentDebug", "title = " + currentPatent.getTitle());
            Log.d("PatentDebug", "applicant = " + currentPatent.getApplicant().getUsername());
            titleView.setText(currentPatent.getTitle());
            applicantView.setText(currentPatent.getApplicant().getUsername());
        }

        if (currentPatent.getSubmitDate() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
            sdf.setTimeZone(TimeZone.getTimeZone("Australia/Sydney"));
            String formattedDate = sdf.format(currentPatent.getSubmitDate());
            dateView.setText(formattedDate);
            Log.d("FishDebug", "Submit date in SubmittedView = " + currentPatent.getSubmitDate());
        }

        profileIcon.setOnClickListener(v -> {
            Intent submittedIntent = new Intent(PatentActivity.this, ApplicantProfile.class);
            startActivity(submittedIntent);
        });

        MaterialButton withdrawBtn = findViewById(R.id.btn_withdraw_submitted);
        withdrawBtn.setOnClickListener(v -> {
            Log.d("WithdrawCheck", "currentUser = " + (currentUser != null ? currentUser.getUsername() : "null"));
            Log.d("WithdrawCheck", "applicant = " + (currentPatent.getApplicant() != null ? currentPatent.getApplicant().getUsername() : "null"));
            Log.d("WithdrawCheck", "equals = " + (currentUser != null && currentUser.equals(currentPatent.getApplicant())));
            Log.d("WithdrawCheck", "status = " + currentPatent.getStatus());
            Log.d("WithdrawCheck", "canWithdraw = " + currentPatent.canWithdraw(currentUser));

            if (currentPatent != null && currentPatent.canWithdraw(currentUser)) {
                currentPatent.withdraw();
                Toast.makeText(this, "Withdrawn", Toast.LENGTH_SHORT).show();
                new UserDAO().uploadPatent(currentPatent);
                switchToMode(PatentFormMode.PUBLIC_VIEW);
            } else {
                Toast.makeText(this, "Cannot withdraw", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupApproverView() {
        TextView applicantView = findViewById(R.id.input_applicant_approver);
        TextView titleView = findViewById(R.id.input_title_approver);
        TextView dateView = findViewById(R.id.input_date_approver);
        ImageView profileIcon = findViewById(R.id.btn_profile_approver);

        MaterialButton approveBtn = findViewById(R.id.btn_approve_approver);
        MaterialButton rejectBtn = findViewById(R.id.btn_reject_approver);

        UserSession userSession = UserSession.getInstance(this);
        currentPatent = userSession.getPatent();

        if (currentPatent != null) {
            titleView.setText(currentPatent.getTitle());
            applicantView.setText(currentPatent.getApplicant().getUsername());

            if (currentPatent.getSubmitDate() != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
                sdf.setTimeZone(TimeZone.getTimeZone("Australia/Sydney"));
                String formattedDate = sdf.format(currentPatent.getSubmitDate());
                dateView.setText(formattedDate);
            }
        }

        profileIcon.setOnClickListener(v -> {
            Intent approvedIntent = new Intent(PatentActivity.this, ApplicantProfile.class);
            startActivity(approvedIntent);
        });

        approveBtn.setOnClickListener(v -> {
            currentPatent.setApprover(currentUser);
            currentPatent.approve(currentUser);
            Toast.makeText(this, "Approved", Toast.LENGTH_SHORT).show();
            new UserDAO().uploadPatent(currentPatent);
            switchToMode(PatentFormMode.PUBLIC_VIEW);
        });

        rejectBtn.setOnClickListener(v -> {
            currentPatent.setApprover(currentUser);
            currentPatent.reject(currentUser);
            Toast.makeText(this, "Rejected", Toast.LENGTH_SHORT).show();
            new UserDAO().uploadPatent(currentPatent);
            switchToMode(PatentFormMode.PUBLIC_VIEW);
        });
    }

    private void setupPublicView() {
        TextView applicantView = findViewById(R.id.input_applicant_public);
        TextView titleView = findViewById(R.id.input_title_public);
        TextView approvalDateView = findViewById(R.id.input_approval_public);

        String approvalDateStr = getIntent().getStringExtra("EXTRA_APPROVAL_DATE");

        if (approvalDateStr != null) {
            approvalDateView.setText(approvalDateStr);
        } else {
            approvalDateView.setText("Not approved");
        }

        Intent intent = getIntent();
        String title = intent.getStringExtra(EXTRA_TITLE);
        String applicant = intent.getStringExtra(EXTRA_APPLICANT);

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
            UserSession.getInstance(this).setPatent(currentPatent);
            if (currentUser == null) {
                currentUser = currentPatent.getApplicant();
            }
            intent.putExtra(EXTRA_USERNAME, currentUser.getUsername());
            intent.putExtra(EXTRA_TITLE, currentPatent.getTitle());
            intent.putExtra(EXTRA_APPLICANT, currentPatent.getApplicant().getUsername());

            if (currentPatent.getApproveDate() != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
                sdf.setTimeZone(TimeZone.getTimeZone("Australia/Sydney"));
                intent.putExtra("EXTRA_APPROVAL_DATE", sdf.format(currentPatent.getApproveDate()));
            }
        }
        startActivity(intent);
        finish();
    }

//    private User loadUserFromJson(String username) {
//        try {
//            InputStream is = getAssets().open("user_data.json");
//            int size = is.available();
//            byte[] buffer = new byte[size];
//            is.read(buffer);
//            is.close();
//            String json = new String(buffer, StandardCharsets.UTF_8);
//
//            JSONArray users = new JSONArray(json);
//            String trimmedInputUsername = username.trim();
//            Log.d("DEBUG", "Looking for user: [" + trimmedInputUsername + "]");
//
//            for (int i = 0; i < users.length(); i++) {
//                JSONObject obj = users.getJSONObject(i);
//                String jsonUsername = obj.getString("username").trim();
//                Log.d("DEBUG", "Checking JSON username: [" + jsonUsername + "]");
//
//                if (jsonUsername.equals(trimmedInputUsername)) {
//                    UserRole role = obj.getString("role").equalsIgnoreCase("approver") ? UserRole.APPROVER : UserRole.APPLICANT;
//                    return new User(obj.getString("username"), role);
//                }
//            }
//            Toast.makeText(this, "No matching user found in JSON", Toast.LENGTH_SHORT).show();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
}


