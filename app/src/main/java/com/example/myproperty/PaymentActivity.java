package com.example.myproperty;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.NumberFormat;
import java.util.Locale;

public class PaymentActivity extends AppCompatActivity {
    private TextView tvPropertyTitle;
    private TextView tvAmount;

    private RadioGroup rgPaymentMethod;
    private RadioButton rbCard;
    private RadioButton rbBank;

    private LinearLayout cardPaymentLayout;
    private LinearLayout bankPaymentLayout;

    private EditText etCardName;
    private EditText etCardNumber;
    private EditText etExpiry;
    private EditText etCvv;

    private Button btnConfirmPayment;

    private String propertyId;
    private String propertyTitle;
    private String paymentType;
    private double propertyPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_payment);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.payment), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initViews();

        getPaymentData();

        displayPaymentData();

        setupPaymentMethod();

        setupConfirmButton();
    }
    private void initViews() {

        tvPropertyTitle =
                findViewById(R.id.tvPropertyTitle);

        tvAmount =
                findViewById(R.id.tvAmount);

        rgPaymentMethod =
                findViewById(R.id.rgPaymentMethod);

        rbCard =
                findViewById(R.id.rbCard);

        rbBank =
                findViewById(R.id.rbBank);

        cardPaymentLayout =
                findViewById(R.id.cardPaymentLayout);

        bankPaymentLayout =
                findViewById(R.id.bankPaymentLayout);

        etCardName =
                findViewById(R.id.etCardName);

        etCardNumber =
                findViewById(R.id.etCardNumber);

        etExpiry =
                findViewById(R.id.etExpiry);

        etCvv =
                findViewById(R.id.etCvv);

        btnConfirmPayment =
                findViewById(R.id.btnConfirmPayment);
    }

    private void getPaymentData() {

        Intent intent = getIntent();

        propertyId =
                intent.getStringExtra(
                        "PROPERTY_ID"
                );

        propertyTitle =
                intent.getStringExtra(
                        "PROPERTY_TITLE"
                );

        propertyPrice =
                intent.getDoubleExtra(
                        "PROPERTY_PRICE",
                        0
                );

        paymentType =
                intent.getStringExtra(
                        "PAYMENT_TYPE"
                );
    }

    private void displayPaymentData() {

        tvPropertyTitle.setText(
                propertyTitle
        );

        NumberFormat formatter =
                NumberFormat.getCurrencyInstance(
                        new Locale("en", "NG")
                );

        formatter.setMaximumFractionDigits(2);
        formatter.setMinimumFractionDigits(2);

        tvAmount.setText(
                formatter.format(propertyPrice)
        );
    }

    private void setupPaymentMethod() {

        rgPaymentMethod.setOnCheckedChangeListener(
                (group, checkedId) -> {

                    if (checkedId == R.id.rbCard) {

                        cardPaymentLayout.setVisibility(
                                LinearLayout.VISIBLE
                        );

                        bankPaymentLayout.setVisibility(
                                LinearLayout.GONE
                        );

                    } else if (checkedId == R.id.rbBank) {

                        cardPaymentLayout.setVisibility(
                                LinearLayout.GONE
                        );

                        bankPaymentLayout.setVisibility(
                                LinearLayout.VISIBLE
                        );
                    }
                }
        );
    }

    private void setupConfirmButton() {

        btnConfirmPayment.setOnClickListener(v -> {

            if (rbCard.isChecked()) {

                processTestCardPayment();

            } else if (rbBank.isChecked()) {

                processTestBankPayment();

            } else {

                Toast.makeText(
                        this,
                        "Please select a payment method",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    private void processTestCardPayment() {

        String name =
                etCardName.getText()
                        .toString()
                        .trim();

        String cardNumber =
                etCardNumber.getText()
                        .toString()
                        .trim();

        String expiry =
                etExpiry.getText()
                        .toString()
                        .trim();

        String cvv =
                etCvv.getText()
                        .toString()
                        .trim();

        if (name.isEmpty()) {

            etCardName.setError(
                    "Enter cardholder name"
            );

            return;
        }

        if (cardNumber.isEmpty()) {

            etCardNumber.setError(
                    "Enter a test card number"
            );

            return;
        }

        if (expiry.isEmpty()) {

            etExpiry.setError(
                    "Enter expiry date"
            );

            return;
        }

        if (cvv.isEmpty()) {

            etCvv.setError(
                    "Enter CVV"
            );

            return;
        }

        // TEST ONLY
        showPaymentSuccess("CARD");
    }

    private void processTestBankPayment() {

        // Test/sandbox only
        showPaymentSuccess("BANK_TRANSFER");
    }

    private void showPaymentSuccess(
            String paymentMethod) {

        Intent intent = new Intent(PaymentActivity.this, PaymentSuccessActivity.class);

        intent.putExtra("PROPERTY_ID", propertyId);

        intent.putExtra("PROPERTY_TITLE", propertyTitle);

        intent.putExtra("PROPERTY_PRICE", propertyPrice);

        intent.putExtra("PAYMENT_TYPE", paymentType);

        intent.putExtra("PAYMENT_METHOD", paymentMethod);

        startActivity(intent);

        finish();
    }
}