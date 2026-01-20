package com.springlove.chef_kitchen_app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class ProductCreateDTO {
    @NotBlank(message = "Dish is must be valid")
    private String dish;

    private String description;

    private String imageUrl;

    @Positive
    private Double price;

    public ProductCreateDTO() {
    }

    public ProductCreateDTO(String dish, String description, String imageUrl, Double price) {
        this.dish = dish;
        this.description = description;
        this.imageUrl = imageUrl;
        this.price = price;
    }

    public String getDish() {
        return dish;
    }

    public void setDish(String dish) {
        this.dish = dish;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
