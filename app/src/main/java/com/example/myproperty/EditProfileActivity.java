package com.example.myproperty;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EditProfileActivity extends AppCompatActivity {
    private EditText etName, etEmail, etPhone;
    private PropertyDB db;
    private String oldEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.edit_profile), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = new PropertyDB(this);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        Button btnSave = findViewById(R.id.btnSave);

        loadUser();

        btnSave.setOnClickListener(v -> saveChanges());
    }
    private void loadUser() {

        SharedPreferences preferences =
                getSharedPreferences("UserSession", MODE_PRIVATE);

        oldEmail = preferences.getString("email", "");

        Cursor cursor = db.getUser(oldEmail);

        if (cursor != null && cursor.moveToFirst()) {

            etName.setText(cursor.getString(
                    cursor.getColumnIndexOrThrow(PropertyDB.COL_NAME)));

            etEmail.setText(cursor.getString(
                    cursor.getColumnIndexOrThrow(PropertyDB.COL_EMAIL)));

            etPhone.setText(cursor.getString(
                    cursor.getColumnIndexOrThrow(PropertyDB.COL_PHONE)));

            cursor.close();
        }
    }

    private void saveChanges() {

        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Invalid email");
            return;
        }

        boolean updated = db.updateUser(oldEmail, name, email, phone);

        if (updated) {

            SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);
            preferences.edit().putString("email", email).apply();

            Toast.makeText(this, "Profile Updated", Toast.LENGTH_SHORT).show();

            finish();

        } else {

            Toast.makeText(this, "Update Failed", Toast.LENGTH_SHORT).show();
        }
    }
}