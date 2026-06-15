package com.sedena.app.feigns;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.sedena.app.entities.Item;

@FeignClient(name="microserviceitem",url="http://localhost:9092")
public interface IItemFeign {
	@GetMapping("/item/id/{id}")
	Item findById(@PathVariable("id") long id);
}
