package com.example.myproperty;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.IOException;
import java.util.List;
import android.text.Editable;
import android.text.TextWatcher;

import com.example.myproperty.adapters.FeaturedAdapter;
import com.example.myproperty.adapters.PropertyListAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvPropertyList;
    private EditText etSearch;
    private RecyclerView rvFeatured;
    private LinearLayout addBtn;
    private LinearLayout favoriteBtn;
    private TextView tvWelcome;
    private PropertyDB db;
    private PropertyListAdapter propertyAdapter;
    private List<Property> propertyList;
    private final ActivityResultLauncher<String[]> locationPermissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), result -> {
            Boolean fineLocation = result.get(Manifest.permission.ACCESS_FINE_LOCATION);
            Boolean coarseLocation = result.get(Manifest.permission.ACCESS_COARSE_LOCATION);
                 if (Boolean.TRUE.equals(fineLocation) || Boolean.TRUE.equals(coarseLocation)) {
                            getCurrentLocation();
                 } else {
                     Toast.makeText(MainActivity.this, "Location permission is required.", Toast.LENGTH_LONG).show();
                 }
    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        db = new PropertyDB(this);

        initViews();
        setupWelcomeName();
        insertSampleProperties();
        setupFeaturedProperties();
        setupPropertyList();
        setupSearch();
        setupClickListeners();
    }

    private void initViews() {

        rvPropertyList = findViewById(R.id.rvPropertyList);
        etSearch = findViewById(R.id.etSearch);
        rvFeatured = findViewById(R.id.rvFeatured);
        addBtn = findViewById(R.id.navAdd);
        favoriteBtn = findViewById(R.id.navFavorite);
        tvWelcome = findViewById(R.id.welcomeTv);
    }
    private void setupFeaturedProperties() {
        rvFeatured.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        FeaturedAdapter featuredAdapter = new FeaturedAdapter(this, db.getAllPropertyList());
        rvFeatured.setAdapter(featuredAdapter);
    }

    private void setupPropertyList() {

        rvPropertyList.setLayoutManager(new LinearLayoutManager(this));
        rvPropertyList.setNestedScrollingEnabled(false);
        propertyList = db.getAllPropertyList();
        propertyAdapter = new PropertyListAdapter(this, propertyList, false);
        rvPropertyList.setAdapter(propertyAdapter);

    }
    @SuppressLint("NotifyDataSetChanged")
    @Override
    protected void onResume() {
        super.onResume();

        if (propertyList != null && propertyAdapter != null) {
            propertyList.clear();
            propertyList.addAll(db.getAllPropertyList());
            propertyAdapter.notifyDataSetChanged();
        }
    }
    @SuppressLint("SetTextI18n")
    private void setupWelcomeName() {

        SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);
        String email = preferences.getString("email", "");

        if (email.isEmpty()) {
            tvWelcome.setText("Welcome, Guest");
            return;
        }

        Cursor cursor = db.getUser(email);

        if (cursor.moveToFirst()) {
            String fullName = cursor.getString(cursor.getColumnIndexOrThrow(PropertyDB.COL_NAME));
            tvWelcome.setText("Welcome, " + fullName);
        } else {
            tvWelcome.setText("Welcome, Guest");
        }

        cursor.close();
    }
    private void setupSearch() {

        etSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                filterProperties(s.toString());

            }

            @Override
            public void afterTextChanged(Editable s) {}

        });

    }

    private void filterProperties(String text) {

        List<Property> filteredList = new ArrayList<>();

        for (Property property : propertyList) {

            String title = property.getTitle() == null ? "" : property.getTitle();
            String description = property.getDescription() == null ? "" : property.getDescription();

            if (title.toLowerCase().contains(text.toLowerCase()) || description.toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(property);
            }
        }

        propertyAdapter.updateList(filteredList);

    }

    private void insertSampleProperties() {

        if (db.getPropertyCount() > 0)
            return;

        db.addProperty(
                "Apartment Sunshine",
                "Brand new apartment",
                520000,
                3,
                2,
                "https://images.unsplash.com/photo-1600585154340-be6161a56a0c",
                "Lekki",
                "Lagos",
                "Apartment",
                ""
        );

        db.addProperty(
                "Oceanview Villa",
                "Luxury villa overlooking the ocean.",
                1250000,
                5,
                4,
                "https://images.unsplash.com/photo-1600596542815-ffad4c1539a9",
                "Ikeja",
                "Lagos",
                "Villa",
                ""
        );

        db.addProperty(
                "Modern Penthouse Loft",
                "Luxury apartment in the city center.",
                780000,
                2,
                2,
                "https://images.unsplash.com/photo-1512917774080-9991f1c4c750",
                "Ikeja",
                "Lagos",
                "Apartment",
                ""
        );

        db.addProperty(
                "Sunset Modern Villa",
                "Beautiful suburban villa.",
                650000,
                4,
                3,
                "https://picsum.photos/600/400",
                "Ikeja",
                "Lagos",
                "Villa",
                ""
        );

    }
    private void getCurrentLocation() {

        if (ContextCompat.checkSelfPermission(this,
                        Manifest.permission.ACCESS_FINE_LOCATION) !=
                        PackageManager.PERMISSION_GRANTED && ContextCompat.checkSelfPermission(
                        this,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                        ) != PackageManager.PERMISSION_GRANTED) {

            locationPermissionLauncher.launch(new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
            });

            return;
        }

        LocationManager locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);

        Location location = null;

        try {

            if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {

                location = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
            }

            if (location == null && locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
                location = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
            }

        } catch (SecurityException e) {
            Toast.makeText(this, "Unable to access your location.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (location == null) {
            Toast.makeText(this, "Unable to get your location. Please turn on GPS.", Toast.LENGTH_LONG).show();
            return;
        }
        showLocation(location);
    }
    private void showLocation(Location location) {

        double latitude = location.getLatitude();
        double longitude = location.getLongitude();

        try {

            Geocoder geocoder = new Geocoder(this, Locale.getDefault());
            List<Address> addresses = geocoder.getFromLocation(latitude, longitude, 1);

            if (addresses != null && !addresses.isEmpty()) {

                String locationText = getString(addresses);

                Toast.makeText(this, "📍 " + locationText, Toast.LENGTH_LONG).show();

            } else {

                Toast.makeText(this, "📍 " + latitude + ", " + longitude, Toast.LENGTH_LONG).show();
            }

        } catch (IOException e) {

            Toast.makeText(this, "📍 " + latitude + ", " + longitude, Toast.LENGTH_LONG).show();
        }
    }

    @NonNull
    private static String getString(List<Address> addresses) {
        Address address = addresses.get(0);

        String city = address.getLocality();
        String state = address.getAdminArea();
        String country = address.getCountryName();

        String locationText = "";

        if (city != null) {
            locationText += city;
        }

        if (state != null) {

            if (!locationText.isEmpty()) {
                locationText += ", ";
            }

            locationText += state;
        }

        if (country != null) {

            if (!locationText.isEmpty()) {
                locationText += ", ";
            }

            locationText += country;
        }
        return locationText;
    }

    @SuppressLint("QueryPermissionsNeeded")
    private void setupClickListeners() {

        favoriteBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoritesActivity.class);
            startActivity(intent);
        });

        addBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddPropertyActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btnLocation).setOnClickListener(v -> {

            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED
                    ||
                    ContextCompat.checkSelfPermission(
                            this,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED) {

                getCurrentLocation();

            } else {

                locationPermissionLauncher.launch(new String[]{
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                });
            }
        });
        findViewById(R.id.btnMap).setOnClickListener(v -> {

            Intent mapIntent = new Intent(Intent.ACTION_VIEW, android.net.Uri.parse("geo:0,0?q=Real Estate"));
            mapIntent.setPackage("com.google.android.apps.maps");

            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);

            } else {
                Toast.makeText(this, "Google Maps is not installed.", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btnTrack).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TrackPropertyActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btnMessages).setOnClickListener(v -> {

            List<Property> properties = db.getAllPropertyList();

            if (properties.isEmpty()) {
                Toast.makeText(MainActivity.this, "No properties available for chat", Toast.LENGTH_SHORT).show();
                return;
            }

            Property property = properties.get(0);
            Intent intent = new Intent(MainActivity.this, AgentChatActivity.class);
            intent.putExtra("PROPERTY_ID", property.getId());
            intent.putExtra("PROPERTY_TITLE", property.getTitle());
            intent.putExtra("OWNER_EMAIL", property.getOwnerEmail());
            startActivity(intent);
        });

        findViewById(R.id.btnAgent).setOnClickListener(v -> {

            String agentPhone = "+2349030140971";

            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + agentPhone));

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(MainActivity.this, "No phone app available", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btnAddProperty).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddPropertyActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.navProfile).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

    }

}