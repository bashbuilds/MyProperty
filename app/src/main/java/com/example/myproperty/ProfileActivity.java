package com.example.myproperty;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {
    private TextView tvName, tvEmail, tvPhone;
    private PropertyDB db;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.profile), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });
        db = new PropertyDB(this);

        // Initialize Views
        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhone = findViewById(R.id.tvPhone);

        Button btnEditProfile = findViewById(R.id.btnEditProfile);
        Button btnListings = findViewById(R.id.btnListings);
        Button btnFavorites = findViewById(R.id.btnFavorites);
        Button btnPassword = findViewById(R.id.btnPassword);
        Button btnLogout = findViewById(R.id.btnLogout);

        SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);

        userEmail = preferences.getString("email", "");

        btnEditProfile.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, EditProfileActivity.class);
            startActivity(intent);
        });

        // My Listings
        btnListings.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, MyListingsActivity.class);
            startActivity(intent);
        });

        // Favorites
        btnFavorites.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, FavoritesActivity.class);
            startActivity(intent);
        });

        // Change Password
        btnPassword.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, ForgotPasswordActivity.class);
            startActivity(intent);

        });

        btnLogout.setOnClickListener(v -> {

            SharedPreferences preference = getSharedPreferences("UserSession", MODE_PRIVATE);

            SharedPreferences.Editor editor = preference.edit();

            editor.clear();

            editor.apply();

            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);

            finish();

        });

    }
    private void loadUserProfile(String email) {

        Cursor cursor = db.getUser(email);

        if (cursor != null && cursor.moveToFirst()) {

            String name = cursor.getString(
                    cursor.getColumnIndexOrThrow(PropertyDB.COL_NAME));

            String phone = cursor.getString(
                    cursor.getColumnIndexOrThrow(PropertyDB.COL_PHONE));

            String userEmail = cursor.getString(
                    cursor.getColumnIndexOrThrow(PropertyDB.COL_EMAIL));

            tvName.setText(name);
            tvPhone.setText(phone);
            tvEmail.setText(userEmail);

            cursor.close();

        }
    }
    @Override
    protected void onResume() {
        super.onResume();

        SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);
        userEmail = preferences.getString("email", "");
        loadUserProfile(userEmail);
    }
}