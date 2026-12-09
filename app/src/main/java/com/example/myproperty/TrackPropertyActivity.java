package com.example.myproperty;


import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TrackPropertyActivity extends AppCompatActivity {

    private PropertyDB db;
    private TextView tvPropertyTitle;
    private TextView tvPropertyLocation;
    private TextView tvCurrentStatus;
    private TextView tvPropertySelected;
    private TextView tvInspection;
    private TextView tvPayment;
    private TextView tvPaymentConfirmed;
    private TextView tvOwnership;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_track_property);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.track_property),
                (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                    return insets;
                }
        );


        // ==============================
        // DATABASE
        // ==============================

        db = new PropertyDB(this);

        ImageView btnBack = findViewById(R.id.btnBack);
        tvPropertyTitle = findViewById(R.id.tvPropertyTitle);
        tvPropertyLocation = findViewById(R.id.tvPropertyLocation);
        tvCurrentStatus = findViewById(R.id.tvCurrentStatus);
        tvPropertySelected = findViewById(R.id.tvPropertySelected);
        tvInspection = findViewById(R.id.tvInspection);
        tvPayment = findViewById(R.id.tvPayment);
        tvPaymentConfirmed = findViewById(R.id.tvPaymentConfirmed);
        tvOwnership = findViewById(R.id.tvOwnership);

        btnBack.setOnClickListener(v -> finish());

        SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);
        String currentUserEmail = preferences.getString("email", "");
        String propertyId = preferences.getString("TRACKED_PROPERTY_ID", "");

        if (propertyId.isEmpty()) {
            showNoProperty();
            return;
        }

        loadProperty(propertyId);
        loadTrackingStatus(propertyId, currentUserEmail);
    }

    @SuppressLint("SetTextI18n")
    private void loadProperty(String propertyId) {

        Property property = db.getPropertyById(propertyId);

        if (property == null) {
            showNoProperty();

            return;
        }
        tvPropertyTitle.setText(property.getTitle());
        tvPropertyLocation.setText("📍 " + property.getCity() + ", " + property.getState());
    }

    @SuppressLint("SetTextI18n")
    private void loadTrackingStatus(String propertyId, String userEmail) {

        tvPropertySelected.setText("✓ Property Selected");

        boolean inspectionBooked = db.hasInspection(propertyId, userEmail);


        if (inspectionBooked) {
            tvInspection.setText("✓ Inspection Booked");

        } else {
            tvInspection.setText("○ Inspection Not Booked");
        }

        boolean paymentStarted = db.hasPayment(propertyId, userEmail);

        if (paymentStarted) {
            tvPayment.setText("✓ Payment Processing");

        } else {
            tvPayment.setText("○ Payment Not Started");
        }

        boolean paymentConfirmed = db.isPaymentConfirmed(propertyId, userEmail);

        if (paymentConfirmed) {
            tvPaymentConfirmed.setText("✓ Payment Confirmed");

        } else {
            tvPaymentConfirmed.setText("○ Payment Confirmed");
        }

        if (paymentConfirmed) {

            tvOwnership.setText("✓ Ownership Transfer");

        } else {
            tvOwnership.setText("○ Ownership Transfer");
        }

        updateCurrentStatus(inspectionBooked, paymentStarted, paymentConfirmed);
    }

    @SuppressLint("SetTextI18n")
    private void updateCurrentStatus(boolean inspectionBooked, boolean paymentStarted, boolean paymentConfirmed) {

        if (paymentConfirmed) {

            tvCurrentStatus.setText("🏠 Ownership Transfer");

        } else if (paymentStarted) {

            tvCurrentStatus.setText("💳 Payment Processing");

        } else if (inspectionBooked) {

            tvCurrentStatus.setText("📅 Inspection Booked");

        } else {
            tvCurrentStatus.setText("🏠 Property Selected");
        }
    }
    @SuppressLint("SetTextI18n")
    private void showNoProperty() {

        tvPropertyTitle.setText("No Property Being Tracked");
        tvPropertyLocation.setText("Select or purchase a property to track it.");
        tvCurrentStatus.setText("No Active Transaction");
        tvPropertySelected.setText("○ Property Selected");
        tvInspection.setText("○ Inspection Booked");
        tvPayment.setText("○ Payment Processing");
        tvPaymentConfirmed.setText("○ Payment Confirmed");
        tvOwnership.setText("○ Ownership Transfer");

        Toast.makeText(this, "You don't have a property to track yet.", Toast.LENGTH_SHORT).show();
    }
}