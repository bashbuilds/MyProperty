package com.example.myproperty;


import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

@SuppressLint("CustomSplashScreen")
public class SplashScreenActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splashscreen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.splash_screen), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        new Handler().postDelayed(() -> {

            SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);

            boolean isLoggedIn = preferences.getBoolean("isLoggedIn", false);

            Intent intent;

            if (isLoggedIn) {
                // Existing logged-in user
                intent = new Intent(SplashScreenActivity.this, MainActivity.class);

            } else {
                // User has not logged in
                intent = new Intent(SplashScreenActivity.this, SignUpActivity.class);
            }
            startActivity(intent);
            finish();

        }, 2000);

    }
}


