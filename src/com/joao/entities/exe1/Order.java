package com.joao.entities.exe1;

import java.util.ArrayList;
import java.util.List;

public class Order {
	private Integer id;
	private List<OrderItem> itens = new ArrayList<>();
	
	public Order() {
		// TODO Auto-generated constructor stub
	}

	public Order(Integer id, List<OrderItem> itens) {
	 
		this.id = id;
		itens = itens;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public List<OrderItem> getItens() {
		return itens;
	}
	
	
	public void addItem(OrderItem item) {
		itens.add(item);
	}
	public void removeItem(Order item) {
		itens.remove(item);
	}
	public Double totalValue() {
		return 0.0;
	}

}
