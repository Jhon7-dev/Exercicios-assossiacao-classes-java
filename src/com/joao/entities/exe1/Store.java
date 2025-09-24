package com.joao.entities.exe1;

import java.util.ArrayList;
import java.util.List;

public class Store {
	private String name;
	private List<Order> orders = new ArrayList<>();

	public Store() {
		// TODO Auto-generated constructor stub
	}

	public Store(String name, List<Order> orders) {

		this.name = name;
		this.orders = orders;
	}

	public void addOrder(Order order) {
		orders.add(order);
	}

	public void removeOrder(Order order) {
		orders.remove(order);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Order> getOrders() {
		return orders;
	}

	public void setOrders(List<Order> orders) {
		this.orders = orders;
	}

}
