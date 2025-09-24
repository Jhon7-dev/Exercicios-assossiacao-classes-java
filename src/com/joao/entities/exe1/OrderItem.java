package com.joao.entities.exe1;

public class OrderItem {
	private String name;
	private Integer quantity;
	private Double unitPrice;
	
	public OrderItem() {
		// TODO Auto-generated constructor stub
	}

	public OrderItem(String name, Integer quantity, Double unitPrice) {
		 
		this.name = name;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
	}
	
	public Double subtotal() {
		return getUnitPrice()*getQuantity();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}
	
}
