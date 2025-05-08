package com.example.smartpatentapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.chip.Chip;

public class AI_Assistant extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ai_assistant);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //return to the main interface
        ImageView home = findViewById(R.id.home);
        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        TextView answer = findViewById(R.id.answer_output);
        EditText question=findViewById(R.id.type_question);

        /**
         * When the user clicks on a predefined question,
         * that question should automatically appear in the input field, replacing any existing text.
         */
        Chip question1=findViewById(R.id.question1);
        Chip question2=findViewById(R.id.question2);
        Chip question3=findViewById(R.id.question3);
        Chip question4=findViewById(R.id.question4);

        View.OnClickListener chipClickListener= view->{
            Chip chip = (Chip) view;
            String chipText = chip.getText().toString();
            question.setText(chipText);
        };

        question1.setOnClickListener(chipClickListener);
        question2.setOnClickListener(chipClickListener);
        question3.setOnClickListener(chipClickListener);
        question4.setOnClickListener(chipClickListener);

        Button ask=findViewById(R.id.ask_button);
        ask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input_question = question.getText().toString();
                BaseLLM huggingFaceLLM=LLMFactory.createLLM(getApplicationContext(),"Gemini");
                if (!input_question.isEmpty()) {
                    answer.setText("Generating answer...");

                    huggingFaceLLM.ask(input_question, new LLMCallback() {

                        @Override
                        public void onSuccess(String response) {
                            runOnUiThread(() ->{
                                String cleaned = response.replaceAll("\\*", "");
                                answer.setText(cleaned);
                            });
                        }

                        @Override
                        public void onError(String errorMessage) {
                            runOnUiThread(() -> Toast.makeText(AI_Assistant.this, errorMessage, Toast.LENGTH_SHORT).show());
                        }
                    });
                }
                else {
                    Toast.makeText(AI_Assistant.this, "Please input your question!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        TextView answer = findViewById(R.id.answer_output);
        super.onSaveInstanceState(outState);
        outState.putString("answer_text", answer.getText().toString());
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        String restored = savedInstanceState.getString("answer_text");
        if (restored != null) {
            TextView answer = findViewById(R.id.answer_output);
            answer.setText(restored);
        }
    }
}