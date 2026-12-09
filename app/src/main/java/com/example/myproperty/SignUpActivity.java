package com.example.myproperty;

import android.annotation.SuppressLint;
import android.content.Intent;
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

public class SignUpActivity extends AppCompatActivity {

    private EditText etFullName, etEmail, etPassword, phoneNumber;
    private PropertyDB db;

    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.sign_up), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Database
        db = new PropertyDB(this);

        // Initialize Views
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        phoneNumber = findViewById(R.id.phoneNumber);
        Button btnSignUp = findViewById(R.id.btnSignUp);
        Button btnTabLogin = findViewById(R.id.btnTabLogin);

        setupPasswordToggle();

        btnTabLogin.setOnClickListener(v -> startActivity(new Intent(SignUpActivity.this, LoginActivity.class)));
        btnSignUp.setOnClickListener(v -> registerUser());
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

                            // Hide password
                            etPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            etPassword.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.visibility_off, 0);
                            isPasswordVisible = false;

                        } else {

                            // Show password
                            etPassword.setTransformationMethod(null);
                            etPassword.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.visibility_on, 0);
                            isPasswordVisible = true;
                        }

                        // Keep cursor at end
                        etPassword.setSelection(etPassword.getText().length());

                        return true;
                    }
                }
            }

            return false;
        });
    }

    private void registerUser() {

        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String phone = phoneNumber.getText().toString().trim();

        if (fullName.isEmpty() || email.isEmpty() || password.isEmpty() || phone.isEmpty()) {

            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email");
            return;
        }

        if (db.emailExists(email)) {
            etEmail.setError("Email already registered");
            return;
        }

        if (password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters");
            return;
        }

        boolean success = db.registerUser(
                fullName,
                email,
                phone,
                password
        );

        if (success) {
            Toast.makeText(this, "Registration Successful", Toast.LENGTH_LONG).show();
            startActivity(new Intent(SignUpActivity.this, LoginActivity.class));
            finish();

        } else {
            Toast.makeText(this, "Registration Failed", Toast.LENGTH_LONG).show();
        }
    }
}