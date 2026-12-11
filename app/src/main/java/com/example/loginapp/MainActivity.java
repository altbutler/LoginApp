package com.example.loginapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
    private int count = 0;
    private TextView countText;

    public static final String EXTRA_NAME = "com.example.campusevents.EXTRA_NAME";
    public static final String EXTRA_EMAIL = "com.example.campusevents.EXTRA_EMAIL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button registerButton = findViewById(R.id.register_button);

        TextView nameInput = findViewById(R.id.nameInput);
        TextView emailInput = findViewById(R.id.emailInput);
        TextView statusText = findViewById(R.id.status_message);

        registerButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();

            if (name.isEmpty()) {
                statusText.setText("Enter your full name first.");
                return;
            }

            if (email.isEmpty()) {
                statusText.setText("Enter your student email first.");
                return;
            }

            Intent intent = new Intent(MainActivity.this, RegistrationDetailsActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            intent.putExtra(EXTRA_EMAIL, email);
            startActivity(intent);
        });
    }

    private static final String TAG = "Tecson";
    @Override protected void onStart() {
        super.onStart(); Log.d(TAG, "onStart");
    }

    @Override protected void onResume() {
        super.onResume(); Log.d(TAG, "onResume");
    }

    @Override protected void onPause() {
        super.onPause(); Log.d(TAG, "onPause");
    }

    @Override protected void onStop() {
        super.onStop(); Log.d(TAG, "onStop");
    }

    @Override protected void onRestart() {
        super.onRestart(); Log.d(TAG, "onStop");
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("count", count);
    }

}