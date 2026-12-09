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

public class PaymentSummaryActivity extends AppCompatActivity {
    private TextView tvPropertyTitle;
    private TextView tvLocation;
    private TextView tvPrice;
    private TextView tvPaymentType;

    private Button btnContinuePayment;

    private String propertyId;
    private String propertyTitle;
    private String city;
    private String state;
    private String paymentType;

    private double propertyPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_payment_summary);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.payment_summary), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initViews();

        getPropertyData();

        displayPropertyData();

        setupClickListener();
    }
    private void initViews() {

        tvPropertyTitle = findViewById(R.id.tvPropertyTitle);
        tvLocation = findViewById(R.id.tvLocation);
        tvPrice = findViewById(R.id.tvPrice);
        tvPaymentType = findViewById(R.id.tvPaymentType);
        btnContinuePayment = findViewById(R.id.btnContinuePayment);
    }

    private void getPropertyData() {

        Intent intent = getIntent();

        propertyId = intent.getStringExtra("PROPERTY_ID");

        propertyTitle = intent.getStringExtra("PROPERTY_TITLE");

        propertyPrice = intent.getDoubleExtra("PROPERTY_PRICE", 0);

        String imageUrl = intent.getStringExtra("PROPERTY_IMAGE");

        city = intent.getStringExtra("PROPERTY_CITY");

        state = intent.getStringExtra("PROPERTY_STATE");

        paymentType = intent.getStringExtra("PAYMENT_TYPE");
    }

    @SuppressLint("SetTextI18n")
    private void displayPropertyData() {

        tvPropertyTitle.setText(propertyTitle);

        tvLocation.setText("📍 " + city + ", " + state);

        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("en", "NG"));

        formatter.setMaximumFractionDigits(2);
        formatter.setMinimumFractionDigits(2);

        tvPrice.setText(formatter.format(propertyPrice));

        if ("BUY".equals(paymentType)) {

            tvPaymentType.setText("Purchase");

        } else {

            tvPaymentType.setText("Rent");
        }
    }

    private void setupClickListener() {

        btnContinuePayment.setOnClickListener(v -> {

            Intent intent = new Intent(PaymentSummaryActivity.this, PaymentActivity.class);

            intent.putExtra("PROPERTY_ID", propertyId);

            intent.putExtra("PROPERTY_TITLE", propertyTitle);

            intent.putExtra("PROPERTY_PRICE", propertyPrice);

            intent.putExtra("PAYMENT_TYPE", paymentType);

            startActivity(intent);
        });
    }
}