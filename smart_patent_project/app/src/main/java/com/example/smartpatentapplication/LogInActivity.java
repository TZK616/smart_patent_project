package com.example.smartpatentapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Firebase;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class LogInActivity extends AppCompatActivity {
    /**
     * LogInActivity is the login screen of the SmartPatentApplication.
     *
     * This activity allows users to log in using Firebase Authentication by entering their email and password.
     * Upon successful login, it authenticates the user via a custom AuthenticationService and updates the shared UserSession.
     *
     * Special handling is applied for the approver account (e.g., comp6442@anu.edu.au),
     * including the initialization of background tasks via PeriodicExecutor.
     *
     * Features:
     * - Input validation for username and password fields
     * - Firebase email/password authentication
     * - Toast-based user feedback for login status
     * - Session state management through a singleton UserSession
     * - Redirection to MainActivity upon successful login
     *
     * @author: Jingwen Zhang
     * line 96-101(if ("comp6442@anu.edu.au".equals(user.getUsername())){...}) @author: Wenyu Dai
     */
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_log_in);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        auth=FirebaseAuth.getInstance();

        ImageView home=findViewById(R.id.home);
        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        Button successLogin=findViewById(R.id.logInButton);
        TextView usernameEdit=findViewById(R.id.userName);
        TextView passwordEdit=findViewById(R.id.userPassword);
        AuthenticationService authService=new AuthenticationService();
        UserSession userSession=UserSession.getInstance(this);
        successLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username=usernameEdit.getText().toString();
                String password=passwordEdit.getText().toString();
                if (username==null||username.trim().isEmpty() || password==null||password.trim().isEmpty()) {
                    Toast.makeText(LogInActivity.this, "Username or password cannot be empty.", Toast.LENGTH_SHORT).show();
                    return;
                }
                //use firebase authentication to log in
                auth.signInWithEmailAndPassword(username, password)
                    .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                Toast.makeText(LogInActivity.this, "Login Succeeded!", Toast.LENGTH_SHORT).show();
                                authService.authenticate(username, new AuthenticationService.AuthenticationCallback() {
                                    @Override
                                    public void onAuthenticated(User user) {
                                        if (user!=null){
                                            Toast.makeText(LogInActivity.this, "Hello, "+user.getUsername()+"!", Toast.LENGTH_SHORT).show();
                                            userSession.login(user);
                                            if ("comp6442@anu.edu.au".equals(user.getUsername())) {
                                                Log.d("ApplicantPatentLog", "---comp---: " + user.getRole());
                                                Toast.makeText(LogInActivity.this, "Welcome Approver", Toast.LENGTH_SHORT).show();
                                                PeriodicExecutor executor = new PeriodicExecutor(getApplicationContext());
                                                executor.start();
                                            }

                                            Intent intent=new Intent(LogInActivity.this, MainActivity.class);
                                            startActivity(intent);
                                            finish();
                                        }
                                        else{
                                            Toast.makeText(LogInActivity.this, "User data not found.", Toast.LENGTH_SHORT).show();
                                        }
                                    }
                                });
                            }
                            else {
                                Toast.makeText(LogInActivity.this, "Authentication failed.", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
            }
        });
    }

}