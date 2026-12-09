package com.example.myproperty;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myproperty.adapters.PropertyListAdapter;

import java.util.List;

public class FavoritesActivity extends AppCompatActivity {

    private RecyclerView rvFavorites;
    private LinearLayout layoutEmpty;

    private PropertyDB db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favourites);
        rvFavorites = findViewById(R.id.rvFavorites);
        layoutEmpty = findViewById(R.id.layoutEmpty);
        Button btnBrowse = findViewById(R.id.btnBrowse);

        db = new PropertyDB(this);

        rvFavorites.setLayoutManager(new LinearLayoutManager(this));

        btnBrowse.setOnClickListener(v -> {
            Intent intent = new Intent(FavoritesActivity.this, MainActivity.class);
            startActivity(intent);
            finish();

        });

        loadFavorites();
    }

    @Override
    protected void onResume() {
        super.onResume();

        loadFavorites();
    }

    private void loadFavorites() {

        List<Property> favoriteList = db.getFavoriteProperties();
        if (favoriteList.isEmpty()) {

            layoutEmpty.setVisibility(View.VISIBLE);
            rvFavorites.setVisibility(View.GONE);

        } else {

            layoutEmpty.setVisibility(View.GONE);
            rvFavorites.setVisibility(View.VISIBLE);

            PropertyListAdapter adapter = new PropertyListAdapter(this, favoriteList, true);
            rvFavorites.setAdapter(adapter);
        }
    }
}
