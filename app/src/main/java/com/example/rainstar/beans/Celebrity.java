package com.example.rainstar.beans;

public class Celebrity {
    private int celebrityId;
    private String fullName;
    private String imageUrl;
    private float starRating;
    private static int idGenerator = 0;

    public Celebrity(String fullName, String imageUrl, float starRating) {
        this.celebrityId = ++idGenerator;
        this.fullName = fullName;
        this.imageUrl = imageUrl;
        this.starRating = starRating;
    }

    // Getters
    public int getCelebrityId() { return celebrityId; }
    public String getFullName() { return fullName; }
    public String getImageUrl() { return imageUrl; }
    public float getStarRating() { return starRating; }

    // Setters
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public void setStarRating(float starRating) { this.starRating = starRating; }
}
