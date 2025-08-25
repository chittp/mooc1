package com.perfume.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Product {
	private int id;
	private String name;
	private String description;
	private String brand;
	private String color;
	private BigDecimal price;
	private int categoryId;
	private String imageUrl;
	private int stock;
	private double averageRating;
	private boolean featured;
	private boolean bestSeller;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
	public String getBrand() { return brand; }
	public void setBrand(String brand) { this.brand = brand; }
	public String getColor() { return color; }
	public void setColor(String color) { this.color = color; }
	public BigDecimal getPrice() { return price; }
	public void setPrice(BigDecimal price) { this.price = price; }
	public int getCategoryId() { return categoryId; }
	public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
	public String getImageUrl() { return imageUrl; }
	public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
	public int getStock() { return stock; }
	public void setStock(int stock) { this.stock = stock; }
	public double getAverageRating() { return averageRating; }
	public void setAverageRating(double averageRating) { this.averageRating = averageRating; }
	public boolean isFeatured() { return featured; }
	public void setFeatured(boolean featured) { this.featured = featured; }
	public boolean isBestSeller() { return bestSeller; }
	public void setBestSeller(boolean bestSeller) { this.bestSeller = bestSeller; }
	public LocalDateTime getCreatedAt() { return createdAt; }
	public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
	public LocalDateTime getUpdatedAt() { return updatedAt; }
	public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}