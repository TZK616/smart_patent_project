package com.example.smartpatentapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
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
