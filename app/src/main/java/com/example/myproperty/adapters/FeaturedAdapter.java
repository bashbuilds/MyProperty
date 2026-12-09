package com.example.myproperty.adapters;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myproperty.Property;
import com.example.myproperty.R;

import java.util.List;

public class FeaturedAdapter extends RecyclerView.Adapter<FeaturedAdapter.FeaturedViewHolder> {

    private final Context context;
    private final List<Property> featuredList;

    public FeaturedAdapter(Context context, List<Property> featuredList) {
        this.context = context;
        this.featuredList = featuredList;
    }

    @NonNull
    @Override
    public FeaturedViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_featured_property, parent, false);

        return new FeaturedViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FeaturedViewHolder holder, int position) {

        Property property = featuredList.get(position);

        holder.tvTitle.setText(property.getTitle());

        holder.tvPrice.setText(
                String.format("$%,.0f", property.getPrice())
        );

        holder.tvLocation.setText(
                property.getCity() + ", " + property.getState()
        );

        String image = property.getImageUrl();

        if (image != null && image.startsWith("content://")) {

            holder.imgFeatured.setImageURI(Uri.parse(image));

        } else {

            Glide.with(context)
                    .load(image)
                    .placeholder(R.drawable.ic_image_placeholder)
                    .error(R.drawable.ic_image_placeholder)
                    .centerCrop()
                    .into(holder.imgFeatured);
        }

        holder.itemView.setOnClickListener(v -> {

            // Future:
            // Open Property Detail Activity

        });
    }

    @Override
    public int getItemCount() {
        return featuredList == null ? 0 : featuredList.size();
    }

    static class FeaturedViewHolder extends RecyclerView.ViewHolder {

        CardView cardFeatured;
        ImageView imgFeatured;

        TextView tvTitle;
        TextView tvLocation;
        TextView tvPrice;

        public FeaturedViewHolder(@NonNull View itemView) {
            super(itemView);

            cardFeatured = itemView.findViewById(R.id.cardFeatured);

            imgFeatured = itemView.findViewById(R.id.imgFeatured);

            tvTitle = itemView.findViewById(R.id.tvFeaturedTitle);

            tvLocation = itemView.findViewById(R.id.tvFeaturedLocation);

            tvPrice = itemView.findViewById(R.id.tvFeaturedPrice);
        }
    }
}