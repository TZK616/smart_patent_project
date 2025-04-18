package com.example.smartpatentapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button iconBeforeLogin;
    private ImageView iconAfterLogin;
    private ActivityResultLauncher<Intent> loginLauncher;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        iconBeforeLogin=findViewById(R.id.btn_login);
        iconAfterLogin=findViewById(R.id.profileImage);

        iconBeforeLogin.setVisibility(View.VISIBLE);
        iconAfterLogin.setVisibility(View.GONE);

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

        CardView register=findViewById(R.id.card_register);
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UserSession userSession=UserSession.getInstance(MainActivity.this);
                UserState userState=userSession.userState;
                if (userState instanceof GuestState){
                    Toast.makeText(MainActivity.this, "Please log in!", Toast.LENGTH_SHORT).show();
                    Intent intent=new Intent(MainActivity.this, LogInActivity.class);
                    loginLauncher.launch(intent);
                }
                else if (userState instanceof ApplicationState){
                    //will be done by hannah
                }
                else{
                    Toast.makeText(MainActivity.this, "You cannot register patent!", Toast.LENGTH_SHORT).show();
                }
            }
        });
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
