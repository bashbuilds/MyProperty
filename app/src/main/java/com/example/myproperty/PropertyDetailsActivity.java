package com.example.myproperty;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;


import com.example.myproperty.adapters.PropertyImageAdapter;

import java.util.ArrayList;
import java.util.List;

public class PropertyDetailsActivity extends AppCompatActivity {
    private PropertyDB db;

    private LinearLayout dotsIndicatorLayout;
    private final ArrayList<ImageView> dots = new ArrayList<>();
    private int currentDotPosition = 0;

    @SuppressLint({"DefaultLocale", "SetTextI18n"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_property_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.property_details), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = new PropertyDB(this);

        String propertyId = getIntent().getStringExtra("id");
        String propertyTitle = getIntent().getStringExtra("title");
        String propertyCity = getIntent().getStringExtra("city");
        String propertyState = getIntent().getStringExtra("state");

        ViewPager2 viewPagerImages = findViewById(R.id.viewPagerImages);
        dotsIndicatorLayout = findViewById(R.id.dotsIndicatorLayout);
        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvType = findViewById(R.id.tvType);
        TextView tvPrice = findViewById(R.id.tvPrice);
        TextView tvLocation = findViewById(R.id.tvLocation);
        TextView tvBedrooms = findViewById(R.id.tvBedrooms);
        TextView tvBathrooms = findViewById(R.id.tvBathrooms);
        TextView tvDescription = findViewById(R.id.tvDescription);

        Button btnCall = findViewById(R.id.btnCall);
        Button btnFavorite = findViewById(R.id.btnFavorite);
        Button btnBook = findViewById(R.id.btnBook);

        // Receive data from MainActivity/Adapter
        String title = getIntent().getStringExtra("title");
        String description = getIntent().getStringExtra("description");
        double price = getIntent().getDoubleExtra("price", 0);
        int bedrooms = getIntent().getIntExtra("bedrooms", 0);
        int bathrooms = getIntent().getIntExtra("bathrooms", 0);
        String city = getIntent().getStringExtra("city");
        String state = getIntent().getStringExtra("state");
        String type = getIntent().getStringExtra("type");
        String image = getIntent().getStringExtra("image");

        tvTitle.setText(title);
        tvType.setText(type);
        tvPrice.setText(String.format("$%,.0f", price));
        tvLocation.setText(city + ", " + state);
        tvBedrooms.setText(bedrooms + " Bedrooms");
        tvBathrooms.setText(bathrooms + " Bathrooms");
        tvDescription.setText(description);

        // ==============================
        // LOAD ALL PROPERTY IMAGES
        // ==============================

        List<String> images = db.getPropertyImages(propertyId);

        PropertyImageAdapter adapter = new PropertyImageAdapter(this, images);
        viewPagerImages.setAdapter(adapter);

        setupDotsIndicator(images.size());

        viewPagerImages.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                updateActiveDot(position);
            }
        });

        btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+2349030140971"));
            startActivity(intent);
        });


        // Check current favorite status
        boolean isFavorite = db.isFavorite(propertyId);

        if (isFavorite) {
            btnFavorite.setText("❤️ Favorited");
        } else {
            btnFavorite.setText("♡ Add to Favorites");
        }

        btnFavorite.setOnClickListener(v -> {

            boolean currentlyFavorite = db.isFavorite(propertyId);
            boolean newFavoriteState = !currentlyFavorite;
            db.updateFavorite(propertyId, newFavoriteState);

            if (newFavoriteState) {

                btnFavorite.setText("❤️ Favorited");

                Toast.makeText(PropertyDetailsActivity.this, "Added to Favorites", Toast.LENGTH_SHORT).show();

            } else {

                btnFavorite.setText("♡ Add to Favorites");
                Toast.makeText(PropertyDetailsActivity.this, "Removed from Favorites", Toast.LENGTH_SHORT).show();
            }
        });
        btnBook.setOnClickListener(v -> {

            Intent intent = new Intent(PropertyDetailsActivity.this, BookInspectionActivity.class);
            intent.putExtra("PROPERTY_ID", propertyId);
            intent.putExtra("PROPERTY_TITLE", propertyTitle);
            intent.putExtra("PROPERTY_CITY", propertyCity);
            intent.putExtra("PROPERTY_STATE", propertyState);
            startActivity(intent);
        });
    }

    // ==============================
    // DOTS INDICATOR
    // ==============================

    private void setupDotsIndicator(int imageCount) {
        dotsIndicatorLayout.removeAllViews();
        dots.clear();

        int sizePx = (int) (8 * getResources().getDisplayMetrics().density);

        for (int i = 0; i < imageCount; i++) {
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
}