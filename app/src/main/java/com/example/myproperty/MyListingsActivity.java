package com.example.myproperty;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myproperty.adapters.PropertyListAdapter;

import java.util.List;

public class MyListingsActivity extends AppCompatActivity {
    private RecyclerView rvMyListings;
    private View layoutEmpty;

    private PropertyDB db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_listings);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.my_listings_), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = new PropertyDB(this);

        rvMyListings = findViewById(R.id.rvMyListings);
        layoutEmpty = findViewById(R.id.layoutEmpty);
        Button btnAddProperty = findViewById(R.id.btnAddProperty);

        rvMyListings.setLayoutManager(
                new LinearLayoutManager(this)
        );

        btnAddProperty.setOnClickListener(v -> {

            Intent intent = new Intent(MyListingsActivity.this, AddPropertyActivity.class);
            startActivity(intent);
        });

        loadMyListings();
    }

    private void loadMyListings() {

        SharedPreferences preferences =
                getSharedPreferences("UserSession", MODE_PRIVATE);

        String ownerEmail =
                preferences.getString("email", "");

        List<Property> myProperties = db.getUserProperties(ownerEmail);

        if (myProperties == null || myProperties.isEmpty()) {

            // No properties
            rvMyListings.setVisibility(View.GONE);
            layoutEmpty.setVisibility(View.VISIBLE);

        } else {

            // Properties exist
            rvMyListings.setVisibility(View.VISIBLE);
            layoutEmpty.setVisibility(View.GONE);

            PropertyListAdapter adapter = new PropertyListAdapter(
                    this,
                    myProperties,
                    true
            );

            rvMyListings.setAdapter(adapter);
        }
    }

    @Override
    protected void onResume() {

        super.onResume();

        loadMyListings();
    }

}