package com.sedena.app.controllers;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sedena.app.entities.Item;
import com.sedena.app.services.IServices;

@RestController
@RequestMapping("/cart")
public class MicroserviceController {
		
	private IServices service;
	public MicroserviceController(IServices service) {
		this.service=service;
	}

	@PostMapping
	public ResponseEntity<String> insert(@RequestBody long i) {
	    try {
	        if (service.insert(i)) {
	            return new ResponseEntity<>("inserted", HttpStatus.CREATED);
	        } else {
	            return new ResponseEntity<>("revisa request", HttpStatus.BAD_REQUEST);
	        }
	    } catch (Exception ex) {
	        return new ResponseEntity<>("error en server", HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}	

    @GetMapping("/total")
    public ResponseEntity<Double> total() {
        return ResponseEntity.ok(service.total());
    }

    @DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable("id") long id){
		try {
			if(service.deleteItem(id))
				return new ResponseEntity<>("eliminado",HttpStatus.OK);
			else
				return new ResponseEntity<>("revisa solicitudt",HttpStatus.BAD_REQUEST);
		}
		catch (NoSuchElementException e) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		catch(Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

    @GetMapping("/showAll")
    public ResponseEntity<List<Item>> showAll() {
        return ResponseEntity.ok(service.showAll());
    }
}
