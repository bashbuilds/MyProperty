package com.example.myproperty;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myproperty.adapters.PropertyImageAdapter;

import java.util.ArrayList;

public class AddPropertyActivity extends AppCompatActivity {
    private EditText etTitle;
    private EditText etDescription;
    private EditText etPrice;
    private EditText etBedrooms;
    private EditText etBathrooms;
    private EditText etCity;
    private EditText etState;
    private Spinner spPropertyType;
    private CheckBox chkParking;
    private CheckBox chkSwimmingPool;
    private CheckBox chkSecurity;
    private CheckBox chkGym;
    private PropertyDB db;
    private final ArrayList<String> selectedImages = new ArrayList<>();
    private RecyclerView rvSelectedImages;
    private PropertyImageAdapter selectedImagesAdapter;

    // Dots indicator
    private LinearLayout dotsIndicatorLayout;
    private final ArrayList<ImageView> dots = new ArrayList<>();
    private int currentDotPosition = 0;

    @SuppressLint("NotifyDataSetChanged")
    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {

        if (result.getResultCode() != RESULT_OK || result.getData() == null) {
            return;
        }
        Intent data = result.getData();
        selectedImages.clear();

        // Multiple images
        // Multiple images
        if (data.getClipData() != null) {

            int count = data.getClipData().getItemCount();

            for (int i = 0; i < count; i++) {

                Uri uri = data.getClipData()
                        .getItemAt(i)
                        .getUri();

                String localPath = copyImageToInternalStorage(uri);
                if (localPath != null) {
                    selectedImages.add(localPath);
                }
            }

        }

        // Single image
        else if (data.getData() != null) {
            Uri uri = data.getData();
            String localPath = copyImageToInternalStorage(uri);
            if (localPath != null) selectedImages.add(localPath);
        }

        // same for the clipData multi-image loop — copy each uri before adding

        // Update RecyclerView
        if (!selectedImages.isEmpty()) {
            rvSelectedImages.setVisibility(View.VISIBLE);
            selectedImagesAdapter.notifyDataSetChanged();
            setupDotsIndicator();

            Toast.makeText(AddPropertyActivity.this, selectedImages.size() + " image(s) selected", Toast.LENGTH_SHORT).show();
        }
    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_property);

        db = new PropertyDB(this);
        rvSelectedImages = findViewById(R.id.rvSelectedImages);
        rvSelectedImages.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        selectedImagesAdapter = new PropertyImageAdapter(this, selectedImages);
        rvSelectedImages.setAdapter(selectedImagesAdapter);

        dotsIndicatorLayout = findViewById(R.id.dotsIndicatorLayout);

        // Snap so each swipe lands cleanly on one image
        new PagerSnapHelper().attachToRecyclerView(rvSelectedImages);

        rvSelectedImages.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    LinearLayoutManager lm = (LinearLayoutManager) recyclerView.getLayoutManager();
                    if (lm != null) {
                        int position = lm.findFirstVisibleItemPosition();
                        updateActiveDot(position);
                    }
                }
            }
        });

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        etPrice = findViewById(R.id.etPrice);
        etBedrooms = findViewById(R.id.etBedrooms);
        etBathrooms = findViewById(R.id.etBathrooms);
        etCity = findViewById(R.id.etCity);
        etState = findViewById(R.id.etState);
        spPropertyType = findViewById(R.id.spPropertyType);
        chkParking = findViewById(R.id.chkParking);
        chkSwimmingPool = findViewById(R.id.chkSwimmingPool);
        chkSecurity = findViewById(R.id.chkSecurity);
        chkGym = findViewById(R.id.chkGym);
        Button btnChooseImage = findViewById(R.id.btnChooseImage);
        Button btnSaveProperty = findViewById(R.id.btnSaveProperty);

        String[] types = {
                "Apartment",
                "Duplex",
                "Villa",
                "Bungalow",
                "Office",
                "Land"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, types);
        spPropertyType.setAdapter(adapter);

        btnChooseImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("image/*");
            intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            imagePickerLauncher.launch(intent);
        });

        btnSaveProperty.setOnClickListener(v -> saveProperty());
    }

    private String copyImageToInternalStorage(Uri sourceUri) {
        try {
            java.io.InputStream in = getContentResolver().openInputStream(sourceUri);
            java.io.File outFile = new java.io.File(getFilesDir(), "property_" + System.currentTimeMillis() + "_" + Math.random() + ".jpg");
            java.io.OutputStream out = new java.io.FileOutputStream(outFile);

            byte[] buffer = new byte[4096];
            int len;
            while (true) {
                assert in != null;
                if ((len = in.read(buffer)) == -1) break;
                out.write(buffer, 0, len);
            }
            in.close();
            out.close();

            return outFile.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ==============================
    // DOTS INDICATOR
    // ==============================

    private void setupDotsIndicator() {
        dotsIndicatorLayout.removeAllViews();
        dots.clear();

        int sizePx = (int) (8 * getResources().getDisplayMetrics().density);

        for (int i = 0; i < selectedImages.size(); i++) {
            ImageView dot = new ImageView(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(sizePx, sizePx);
            params.setMargins(6, 0, 6, 0);
            dot.setLayoutParams(params);
            dot.setImageResource(R.drawable.dot_inactive);
            dot.setScaleX(1f);
            dot.setScaleY(1f);
            dots.add(dot);
            dotsIndicatorLayout.addView(dot);
        }

        currentDotPosition = 0;
        if (!dots.isEmpty()) {
            setDotActive(dots.get(0), false);
        }
    }

    private void updateActiveDot(int position) {
        if (position < 0 || position >= dots.size() || position == currentDotPosition) return;

        setDotInactive(dots.get(currentDotPosition));
        setDotActive(dots.get(position), true);
        currentDotPosition = position;
    }

    private void setDotActive(ImageView dot, boolean animate) {
        dot.setImageResource(R.drawable.dot_active);
        if (animate) {
            dot.animate().scaleX(1.4f).scaleY(1.4f).setDuration(150).start();
        } else {
            dot.setScaleX(1.4f);
            dot.setScaleY(1.4f);
        }
    }

    private void setDotInactive(ImageView dot) {
        dot.setImageResource(R.drawable.dot_inactive);
        dot.animate().scaleX(1f).scaleY(1f).setDuration(150).start();
    }

    private void saveProperty() {

        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String city = etCity.getText().toString().trim();
        String state = etState.getText().toString().trim();
        String propertyType = spPropertyType.getSelectedItem().toString();

        String priceText = etPrice.getText().toString().trim();
        String bedroomsText = etBedrooms.getText().toString().trim();
        String bathroomsText = etBathrooms.getText().toString().trim();


        // ==============================
        // GET LOGGED-IN USER
        // ==============================

        SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);

        String ownerEmail = preferences.getString("email", "");


        // ==============================
        // CHECK FIELDS
        // ==============================

        if (TextUtils.isEmpty(title)
                || TextUtils.isEmpty(description)
                || TextUtils.isEmpty(city)
                || TextUtils.isEmpty(state)
                || TextUtils.isEmpty(priceText)
                || TextUtils.isEmpty(bedroomsText)
                || TextUtils.isEmpty(bathroomsText)) {

            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();

            return;
        }


        // ==============================
        // CHECK IMAGES
        // ==============================

        if (selectedImages.isEmpty()) {

            Toast.makeText(this, "Please select at least one image", Toast.LENGTH_SHORT).show();

            return;
        }


        // ==============================
        // CONVERT NUMBERS
        // ==============================

        double price;
        int bedrooms;
        int bathrooms;

        try {
            price = Double.parseDouble(priceText);
            bedrooms = Integer.parseInt(bedroomsText);
            bathrooms = Integer.parseInt(bathroomsText);

        } catch (NumberFormatException e) {

            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
            return;
        }


        // ==============================
        // AMENITIES
        // ==============================

        StringBuilder amenities = new StringBuilder();

        if (chkParking.isChecked()) {

            amenities.append("Parking, ");
        }

        if (chkSwimmingPool.isChecked()) {

            amenities.append("Swimming Pool, ");
        }

        if (chkSecurity.isChecked()) {

            amenities.append("24/7 Security, ");
        }

        if (chkGym.isChecked()) {

            amenities.append("Gym");
        }


        String finalDescription = description + "\n\nAmenities: " + amenities.toString();
        String mainImage = selectedImages.get(0);

        // ==============================
        // SAVE PROPERTY
        // ==============================

        long propertyId = db.addProperty(

                title,
                finalDescription,
                price,
                bedrooms,
                bathrooms,
                mainImage,
                city,
                state,
                propertyType,
                ownerEmail
        );

        if (propertyId == -1) {
            Toast.makeText(this, "Failed to add property", Toast.LENGTH_LONG).show();
            return;
        }

        for (String imageUri : selectedImages) {
            db.addPropertyImage(String.valueOf(propertyId), imageUri);
        }

        Toast.makeText(this, selectedImages.size() + " image(s) saved successfully!", Toast.LENGTH_LONG).show();
        Intent intent = new Intent(AddPropertyActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}