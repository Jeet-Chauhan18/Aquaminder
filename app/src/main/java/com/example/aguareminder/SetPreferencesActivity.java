package com.example.aguareminder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class SetPreferencesActivity extends AppCompatActivity {

    private Button button5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_set_preferences);

        button5 = findViewById(R.id.button5);

        button5.setOnClickListener(v -> {
            // TODO: Save user preferences
            Intent intent = new Intent(SetPreferencesActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}