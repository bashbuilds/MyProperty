package com.example.myproperty;

public class Property {
    private final String id;
    private final String title;
    private final String description;
    private final double price;
    private final int bedrooms;
    private final int bathrooms;
    private final String imageUrl;
    private final String city;
    private final String state;
    private final String propertyType;
    private final String ownerEmail;

    // Favorite status
    private boolean favorite;

    // Constructor
    public Property(
            String id,
            String title,
            String description,
            double price,
            int bedrooms,
            int bathrooms,
            String imageUrl,
            String city,
            String state,
            String propertyType,
            String ownerEmail) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.bedrooms = bedrooms;
        this.bathrooms = bathrooms;
        this.imageUrl = imageUrl;
        this.city = city;
        this.state = state;
        this.propertyType = propertyType;
        this.ownerEmail = ownerEmail;
        this.favorite = false;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public int getBathrooms() {
        return bathrooms;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public String getOwnerEmail() {
        return ownerEmail;
    }
    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }
    public boolean isFavorite() {
        return favorite;
    }

}


