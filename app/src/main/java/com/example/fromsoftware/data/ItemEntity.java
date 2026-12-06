package com.example.fromsoftware.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "items")
public class ItemEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String subtitle;
    private String category;
    private String shortDescription;
    private String detailedDescription;
    private String imageResName;
    private float rating;
    private String releaseYear;
    private boolean isFavorite;

    public ItemEntity(String title, String subtitle, String category, String shortDescription, 
                      String detailedDescription, String imageResName, float rating, 
                      String releaseYear, boolean isFavorite) {
        this.title = title;
        this.subtitle = subtitle;
        this.category = category;
        this.shortDescription = shortDescription;
        this.detailedDescription = detailedDescription;
        this.imageResName = imageResName;
        this.rating = rating;
        this.releaseYear = releaseYear;
        this.isFavorite = isFavorite;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getShortDescription() { return shortDescription; }
    public void setShortDescription(String shortDescription) { this.shortDescription = shortDescription; }

    public String getDetailedDescription() { return detailedDescription; }
    public void setDetailedDescription(String detailedDescription) { this.detailedDescription = detailedDescription; }

    public String getImageResName() { return imageResName; }
    public void setImageResName(String imageResName) { this.imageResName = imageResName; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public String getReleaseYear() { return releaseYear; }
    public void setReleaseYear(String releaseYear) { this.releaseYear = releaseYear; }

    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}
