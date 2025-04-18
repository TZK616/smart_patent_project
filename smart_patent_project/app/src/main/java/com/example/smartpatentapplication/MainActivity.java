package com.example.smartpatentapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private static final int LOGIN_REQUEST_CODE = 1001;
    private Button iconBeforeLogin;
    private ImageView iconAfterLogin;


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

        Button login=findViewById(R.id.btn_login);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this, LogInActivity.class);
                startActivityForResult(intent, LOGIN_REQUEST_CODE);
            }
        });
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data){
        Log.d("DEBUG", "onActivityResult triggered");
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode==LOGIN_REQUEST_CODE && resultCode==RESULT_OK){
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
