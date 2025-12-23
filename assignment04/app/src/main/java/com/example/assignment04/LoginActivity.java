package com.example.assignment04;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);

        // SAFER THEME LOGIC:
        // Using AppCompat themes is safer than MaterialComponents to avoid crashes
        if (prefs.getBoolean("dark_mode", false)) {
            setTheme(androidx.appcompat.R.style.Theme_AppCompat_DayNight_DarkActionBar);
        } else {
            setTheme(androidx.appcompat.R.style.Theme_AppCompat_Light_DarkActionBar);
        }

        super.onCreate(savedInstanceState);

        // 1. Check if already logged in
        if (prefs.getBoolean("isLoggedIn", false)) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        // 2. Bind UI
        EditText etUser = findViewById(R.id.etUsername);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String name = etUser.getText().toString().trim();
            if (!name.isEmpty()) {
                prefs.edit()
                        .putBoolean("isLoggedIn", true)
                        .putString("username", name)
                        .apply();

                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show();
            }
        });
    }
}