package com.sedena.app.entities;

import java.util.ArrayList;
import java.util.List;

public class Shoppingcart {
	private List<Item> items;
	public List<Item> getItems() {
		return items;
	}
	public void setItems(List<Item> items) {
		this.items = items;
	}
	public Shoppingcart() {this.items=new ArrayList<>();}
	
}
