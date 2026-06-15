package com.sedena.app.services;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.sedena.app.entities.Item;
import com.sedena.app.entities.Shoppingcart;
import com.sedena.app.feigns.IItemFeign;

import feign.FeignException.InternalServerError;
import feign.FeignException.NotFound;

@Service
public class ServiceImpl implements IServices{
	private final Shoppingcart cart = new Shoppingcart();
	private IItemFeign feign;
	public ServiceImpl(IItemFeign feign) {this.feign=feign;}
	 @Override
	 public boolean insert(long id) {
		 try {
			 Item feignResponse=feign.findById(id);
			 return cart.getItems().add(feignResponse);
		 }catch(NotFound e) {
			 throw new NoSuchElementException();
		 }catch(InternalServerError ex) {
			 throw new RuntimeException("internal server error");
			 }
	 }
	 @Override
	 public double total() {
	        double suma = 0.0;
	        for (Item item : cart.getItems()) {
	            suma += item.getPrice(); 
	        }
	        return suma;
	 }
	 @Override
	    public boolean deleteItem(long id) {
	        return cart.getItems().removeIf(item -> item.getId() == id);
	    }
	    
	 @Override
	 public List<Item> showAll() {
	   return cart.getItems();
	 }
}
