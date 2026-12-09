package com.example.myproperty;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class BookInspectionActivity extends AppCompatActivity {
    private Button btnSelectDate;
    private Button btnSelectTime;
    private EditText etPhone;
    private EditText etNote;
    private String selectedDate = "";
    private String selectedTime = "";

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_book_inspection);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.book_inspection), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextView tvPropertyTitle = findViewById(R.id.tvPropertyTitle);
        TextView tvPropertyLocation = findViewById(R.id.tvPropertyLocation);
        btnSelectDate = findViewById(R.id.btnSelectDate);
        btnSelectTime = findViewById(R.id.btnSelectTime);
        Button btnConfirmInspection = findViewById(R.id.btnConfirmInspection);
        etPhone = findViewById(R.id.etPhone);
        etNote = findViewById(R.id.etNote);
        ImageButton btnBack = findViewById(R.id.btnBack);


        Intent intent = getIntent();
        String propertyId = intent.getStringExtra("PROPERTY_ID");
        String propertyTitle = intent.getStringExtra("PROPERTY_TITLE");
        String propertyCity = intent.getStringExtra("PROPERTY_CITY");
        String propertyState = intent.getStringExtra("PROPERTY_STATE");

        if (propertyTitle != null) {
            tvPropertyTitle.setText(propertyTitle);
        }
        if (propertyCity != null && propertyState != null) {
            tvPropertyLocation.setText(propertyCity + ", " + propertyState);
        }
        btnBack.setOnClickListener(v -> finish());

        btnSelectDate.setOnClickListener(v -> showDatePicker());

        btnSelectTime.setOnClickListener(v -> showTimePicker());

        btnConfirmInspection.setOnClickListener(v -> confirmInspection());
    }
    private void showDatePicker() {

        Calendar calendar = Calendar.getInstance();

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, selectedYear, selectedMonth, selectedDay) -> {

                    selectedDate = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    btnSelectDate.setText(selectedDate);

                },
                year,
                month,
                day
        );

        dialog.show();
    }

    private void showTimePicker() {

        Calendar calendar = Calendar.getInstance();

        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        @SuppressLint("DefaultLocale")
        TimePickerDialog dialog = new TimePickerDialog(this,
                (view, selectedHour, selectedMinute) -> {

                    String amPm;

                    if (selectedHour >= 12) {
                        amPm = "PM";
                    } else {
                        amPm = "AM";
                    }

                    int displayHour = selectedHour % 12;

                    if (displayHour == 0) {
                        displayHour = 12;
                    }

                    selectedTime = String.format("%02d:%02d %s", displayHour, selectedMinute, amPm);
                    btnSelectTime.setText(selectedTime);

                },
                hour,
                minute,
                false
        );

        dialog.show();
    }

    private void confirmInspection() {

        String phone = etPhone.getText().toString().trim();

        String note = etNote.getText().toString().trim();

        if (note.isEmpty()) {
            etNote.setError("Enter a note");
            etNote.requestFocus();
            return;
        }

        if (selectedDate.isEmpty()) {
            Toast.makeText(this, "Please select an inspection date", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedTime.isEmpty()) {
            Toast.makeText(this, "Please select an inspection time", Toast.LENGTH_SHORT).show();
            return;
        }

        if (phone.isEmpty()) {
            etPhone.setError("Enter your phone number");
            etPhone.requestFocus();
            return;
        }
        Toast.makeText(this, "Inspection booked successfully!", Toast.LENGTH_LONG).show();
        finish();
    }
}