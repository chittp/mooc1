package com.perfume.model;

import java.math.BigDecimal;

public class CartItem {
	private int productId;
	private String productName;
	private String imageUrl;
	private BigDecimal price;
	private int quantity;

	public int getProductId() { return productId; }
	public void setProductId(int productId) { this.productId = productId; }
	public String getProductName() { return productName; }
	public void setProductName(String productName) { this.productName = productName; }
	public String getImageUrl() { return imageUrl; }
	public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
	public BigDecimal getPrice() { return price; }
	public void setPrice(BigDecimal price) { this.price = price; }
	public int getQuantity() { return quantity; }
	public void setQuantity(int quantity) { this.quantity = quantity; }

	public BigDecimal getTotal() {
		return price.multiply(new BigDecimal(quantity));
	}
}