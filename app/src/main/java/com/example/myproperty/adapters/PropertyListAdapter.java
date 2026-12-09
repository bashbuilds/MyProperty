package com.example.myproperty.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myproperty.AgentChatActivity;
import com.example.myproperty.PaymentSummaryActivity;
import com.example.myproperty.Property;
import com.example.myproperty.PropertyDB;
import com.example.myproperty.PropertyDetailsActivity;
import com.example.myproperty.R;

import java.util.List;

public class PropertyListAdapter extends RecyclerView.Adapter<PropertyListAdapter.PropertyViewHolder> {

    private final Context context;
    private List<Property> propertyList;
    private final PropertyDB db;
    private boolean isMyListings = false;

    // Temporary favorite state
    private boolean[] favoriteStates;

    public PropertyListAdapter(Context context, List<Property> propertyList, boolean isMyListings) {

        this.context = context;
        this.propertyList = propertyList;
        db = new PropertyDB(context);
        this.isMyListings = isMyListings;
        favoriteStates = new boolean[propertyList.size()];
    }

    @NonNull
    @Override
    public PropertyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.item_property_card, parent, false);

        return new PropertyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PropertyViewHolder holder, int position) {

        Property property = propertyList.get(position);

        // Property title
        holder.tvTitle.setText(property.getTitle());

        // Property details
        holder.tvPropertyType.setText(property.getPropertyType());

        holder.tvBeds.setText("🛏 " + property.getBedrooms());

        holder.tvBaths.setText("🛁 " + property.getBathrooms());

        // Description
        holder.tvLocation.setText(property.getCity() + ", " + property.getState());
        holder.tvDescription.setText(property.getDescription());

        // Price
        holder.btnPrice.setText(String.format("$%,.0f", property.getPrice()));

        // Load image
        // Load image
        String image = property.getImageUrl();

        Glide.with(context)
                .load(image)
                .placeholder(R.drawable.ic_image_placeholder)
                .error(R.drawable.ic_image_placeholder)
                .into(holder.imgProperty);

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, PropertyDetailsActivity.class);

            intent.putExtra("id", String.valueOf(property.getId()));
            intent.putExtra("title", property.getTitle());
            intent.putExtra("description", property.getDescription());
            intent.putExtra("price", property.getPrice());
            intent.putExtra("bedrooms", property.getBedrooms());
            intent.putExtra("bathrooms", property.getBathrooms());
            intent.putExtra("city", property.getCity());
            intent.putExtra("state", property.getState());
            intent.putExtra("type", property.getPropertyType());
            intent.putExtra("image", property.getImageUrl());

            context.startActivity(intent);

        });

        // ==============================
        // Favorite Button
        // ==============================

        holder.btnFavorite.setOnClickListener(v -> {

            property.setFavorite(!property.isFavorite());

            db.updateFavorite(property.getId(), property.isFavorite());

            holder.btnFavorite.setImageResource(
                    property.isFavorite()
                            ? R.drawable.ic_favorite_filled
                            : R.drawable.ic_favorite_outline
            );
        });

            if (isMyListings) {
                holder.btnDelete.setVisibility(View.VISIBLE);
            } else {
                holder.btnDelete.setVisibility(View.GONE);
            }

        holder.btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(context)
                    .setTitle("Delete Property")
                    .setMessage("Are you sure you want to delete this property?")
                    .setPositiveButton("Delete", (dialog, which) -> {

                        int adapterPosition = holder.getAdapterPosition();

                        if (adapterPosition != RecyclerView.NO_POSITION) {

                            Property propertyToDelete = propertyList.get(adapterPosition);

                            db.deleteProperty(propertyToDelete.getId());

                            propertyList.remove(adapterPosition);

                            notifyItemRemoved(adapterPosition);

                            notifyItemRangeChanged(adapterPosition, propertyList.size());

                            Toast.makeText(context, "Deleted Successfully", Toast.LENGTH_SHORT).show();
                        }

                    })
                    .setNegativeButton("Cancel", null)
                    .show();

        });

        // ==============================
        // Buy Button
        // ==============================

        holder.btnBuyNow.setOnClickListener(v -> {

            Intent intent = new Intent(context, PaymentSummaryActivity.class);
            intent.putExtra("PROPERTY_ID", property.getId());
            intent.putExtra("PROPERTY_TITLE", property.getTitle());
            intent.putExtra("PROPERTY_PRICE", property.getPrice());
            intent.putExtra("PROPERTY_IMAGE", property.getImageUrl());
            intent.putExtra("PROPERTY_CITY", property.getCity());
            intent.putExtra("PROPERTY_STATE", property.getState());
            intent.putExtra("PAYMENT_TYPE", "BUY");
            context.startActivity(intent);
        });
        holder.btnChat.setOnClickListener(v -> {

            Intent intent = new Intent(context, AgentChatActivity.class);
            intent.putExtra("PROPERTY_ID", property.getId());
            intent.putExtra("PROPERTY_TITLE", property.getTitle());
            intent.putExtra("OWNER_EMAIL", property.getOwnerEmail());

            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return propertyList == null ? 0 : propertyList.size();
    }

    // Refresh RecyclerView after searching
    public void updateList(List<Property> newList) {

        propertyList = newList;

        favoriteStates = new boolean[newList.size()];

        notifyDataSetChanged();
    }

    static class PropertyViewHolder extends RecyclerView.ViewHolder {

        ImageView imgProperty;
        ImageView btnFavorite, btnChat;
        TextView tvTitle;
        TextView tvDescription;
        Button btnBuyNow;
        TextView tvLocation;
        TextView tvPropertyType;
        TextView tvBeds;
        TextView tvBaths;
        TextView btnPrice;
        Button btnDelete;

        public PropertyViewHolder(@NonNull View itemView) {
            super(itemView);

            imgProperty = itemView.findViewById(R.id.imgProperty);
            btnFavorite = itemView.findViewById(R.id.btnFavorite);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            btnBuyNow = itemView.findViewById(R.id.btnBuyNow);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvPropertyType = itemView.findViewById(R.id.tvPropertyType);
            tvBeds = itemView.findViewById(R.id.tvBeds);
            tvBaths = itemView.findViewById(R.id.tvBaths);
            btnPrice = itemView.findViewById(R.id.btnPrice);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnChat = itemView.findViewById(R.id.btnChat);
        }
    }
}