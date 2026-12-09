package com.example.myproperty;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.NumberFormat;
import java.util.Locale;

public class PaymentSuccessActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_payment_success);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.payment_success), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextView tvPropertyTitle = findViewById(R.id.tvPropertyTitle);

        TextView tvAmount = findViewById(R.id.tvAmount);

        TextView tvPaymentMethod = findViewById(R.id.tvPaymentMethod);

        Button btnDone = findViewById(R.id.btnDone);
        Intent intent = getIntent();

        String propertyTitle = intent.getStringExtra("PROPERTY_TITLE");

        double amount = intent.getDoubleExtra("PROPERTY_PRICE", 0);

        String paymentMethod = intent.getStringExtra("PAYMENT_METHOD");

        tvPropertyTitle.setText(propertyTitle);

        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("en", "NG"));

        tvAmount.setText(formatter.format(amount));

        if ("CARD".equals(paymentMethod)) {

            tvPaymentMethod.setText("Payment Method: Card");

        } else {

            tvPaymentMethod.setText("Payment Method: Bank Transfer");
        }

        btnDone.setOnClickListener(v -> {

            Intent mainIntent = new Intent(PaymentSuccessActivity.this, MainActivity.class);

            mainIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

            startActivity(mainIntent);

            finish();
        });

    }

}