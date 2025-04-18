package com.example.smartpatentapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;

public class MainActivity extends AppCompatActivity {

    public static InvertedIndexAVLTree globalIndexTree;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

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
