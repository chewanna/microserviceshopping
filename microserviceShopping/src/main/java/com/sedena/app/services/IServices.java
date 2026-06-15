package com.sedena.app.services;

import java.util.List;

import com.sedena.app.entities.Item;

public interface IServices {
	boolean insert(long id);
	double total();
	boolean deleteItem(long id);
	List<Item> showAll();
}
