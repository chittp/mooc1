package com.perfume.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Order {
	private int id;
	private int userId;
	private String status; // PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELED
	private BigDecimal totalAmount;
	private String shippingAddress;
	private String paymentMethod;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }
	public int getUserId() { return userId; }
	public void setUserId(int userId) { this.userId = userId; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public BigDecimal getTotalAmount() { return totalAmount; }
	public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
	public String getShippingAddress() { return shippingAddress; }
	public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }
	public String getPaymentMethod() { return paymentMethod; }
	public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
	public LocalDateTime getCreatedAt() { return createdAt; }
	public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
	public LocalDateTime getUpdatedAt() { return updatedAt; }
	public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}