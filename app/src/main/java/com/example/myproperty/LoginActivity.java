package com.example.myproperty;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private PropertyDB db;

    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_screen);

        SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);

        boolean isLoggedIn = preferences.getBoolean("isLoggedIn", false);

        if (isLoggedIn) {
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
            return;
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login_screen), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        db = new PropertyDB(this);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        Button btnSubmit = findViewById(R.id.login_btn);

        setupPasswordToggle();

        btnSubmit.setOnClickListener(v -> loginUser());
    }

    @SuppressLint("ClickableViewAccessibility")
    private void setupPasswordToggle() {

        etPassword.setOnTouchListener((v, event) -> {

            if (event.getAction() == MotionEvent.ACTION_UP) {

                if (etPassword.getCompoundDrawables()[2] != null) {

                    if (event.getX() >= (etPassword.getWidth()
                            - etPassword.getPaddingEnd()
                            - etPassword.getCompoundDrawables()[2].getIntrinsicWidth())) {

                        if (isPasswordVisible) {

                            etPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            etPassword.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.visibility_off, 0);
                            isPasswordVisible = false;

                        } else {

                            etPassword.setTransformationMethod(null);

                            etPassword.setCompoundDrawablesWithIntrinsicBounds(
                                    0,
                                    0,
                                    R.drawable.visibility_on,
                                    0
                            );

                            isPasswordVisible = true;
                        }

                        etPassword.setSelection(etPassword.getText().length());

                        return true;
                    }
                }
            }

            return false;
        });
    }

    private void loginUser() {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty()) {
            etEmail.setError("Email is required");
            etEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email");
            etEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Password is required");
            etPassword.requestFocus();
            return;
        }

        boolean loginSuccess = db.checkLogin(email, password);

        if (loginSuccess) {

            SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);
            preferences.edit().putBoolean("isLoggedIn", true).putString("email", email).apply();

            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);
            finish();

        } else {
            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_LONG).show();
        }
    }
}