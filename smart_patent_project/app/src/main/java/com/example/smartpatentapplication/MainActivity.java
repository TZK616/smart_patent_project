package com.example.smartpatentapplication;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import android.widget.LinearLayout;
import android.content.Intent;
import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;

public class MainActivity extends AppCompatActivity {
    private Button iconBeforeLogin;
    private ImageView iconAfterLogin;
    private ActivityResultLauncher<Intent> loginLauncher;
    private UserSession userSession;
    private UserState userState;
    private User user;

    public static InvertedIndexAVLTree globalIndexTree;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        iconBeforeLogin=findViewById(R.id.btn_login);
        iconAfterLogin=findViewById(R.id.profileImage);

        iconBeforeLogin.setVisibility(View.VISIBLE);
        iconAfterLogin.setVisibility(View.GONE);


        Log.d("MainActivity", "Starting...");

        // Initialize the inverted index (with file size check)
        if (globalIndexTree == null) {
            File localIndex = new File(getFilesDir(), "invertedindexavltree.json");

            if (localIndex.exists() && localIndex.length() > 10) {
                Log.d("MainActivity", "Loading index from local file: " + localIndex.getAbsolutePath());
                globalIndexTree = InvertedIndexLoader.loadFromFile(localIndex.getAbsolutePath());
            } else {
                Log.d("MainActivity", "Loading index from assets");
                globalIndexTree = InvertedIndexLoader.loadFromAssets(this);
                InvertedIndexSaver.saveToFile(globalIndexTree, localIndex.getAbsolutePath());
                Log.d("MainActivity", "Saved index to local file: " + localIndex.getAbsolutePath());
            }
        }

        // Click to jump to the patent search interface
        LinearLayout layout = findViewById(R.id.layout_patent_search);
        layout.setOnClickListener(v -> {
            Log.d("MainActivity", "Launching PatentSearchService...");
            Intent intent = new Intent(MainActivity.this, PatentSearchService.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        loginLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        iconBeforeLogin.setVisibility(View.GONE);
                        iconAfterLogin.setVisibility(View.VISIBLE);
                    }
                }
        );
        Button login=findViewById(R.id.btn_login);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this, LogInActivity.class);
                loginLauncher.launch(intent);
            }
        });

        // Connect user profile details after clicking profile picture
        iconAfterLogin.setOnClickListener(v -> {
            Log.d("MainActivity", "Launching Applicant Profile...");
            Intent intent = new Intent(MainActivity.this, ApplicantProfile.class);
            startActivity(intent);
        });

        CardView register=findViewById(R.id.card_register);
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                userSession=UserSession.getInstance(MainActivity.this);
                userState=userSession.userState;
                if (userState instanceof GuestState){
                    Toast.makeText(MainActivity.this, "Please log in!", Toast.LENGTH_SHORT).show();
                    Intent intent=new Intent(MainActivity.this, LogInActivity.class);
                    loginLauncher.launch(intent);
                }
                else if (userState instanceof ApplicationState) {
                    String username = userSession.getLoggedInUsername();
                    if (username == null) {
                        Toast.makeText(MainActivity.this, "Unexpected error: user not found", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Intent intent = new Intent(MainActivity.this, PatentActivity.class);
                    intent.putExtra("EXTRA_MODE", PatentFormMode.EDITABLE_VIEW.name());
                    intent.putExtra("LOGGED_IN_USERNAME", username);
                    startActivity(intent);
                }
                else{
                    Toast.makeText(MainActivity.this, "You cannot register patent!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        userSession=UserSession.getInstance(MainActivity.this);
        user = userSession.user;
        if (user == null) {
            iconBeforeLogin.setVisibility(View.VISIBLE);
            iconAfterLogin.setVisibility(View.GONE);
        } else {
            iconBeforeLogin.setVisibility(View.GONE);
            iconAfterLogin.setVisibility(View.VISIBLE);
        }
    }

}

//Test purpose coding for combined xml patent views starts here
//package com.example.smartpatentapplication;
//
//import android.content.Intent;
//import android.os.Bundle;
//
//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//
//public class MainActivity extends AppCompatActivity {
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//
//        Intent intent = new Intent(this, PatentActivity.class);
//        intent.putExtra("EXTRA_MODE", PatentFormMode.EDITABLE_VIEW.name());
//        intent.putExtra("LOGGED_IN_USERNAME", "hu1@patent.edu");
//        startActivity(intent);
//        finish();
//    }
//}
//Test purpose coding for combined xml patent views ends here








//Test purpose MainActivity starts here
//package com.example.smartpatentapplication;
//
//import android.content.Intent;
//import android.os.Bundle;
//
//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//
//public class MainActivity extends AppCompatActivity {
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        Intent intent = new Intent(this, PatentActivity.class);
//        intent.putExtra("EXTRA_MODE", PatentFormMode.EDITABLE_VIEW.name());
//        startActivity(intent);
//        finish();
//    }
//}
//Test purpose MainActivity ends here
