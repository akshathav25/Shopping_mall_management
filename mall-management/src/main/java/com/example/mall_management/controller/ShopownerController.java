package com.example.mall_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.mall_management.entity.Shopowner;
import com.example.mall_management.service.ShopownerService;

//controller class communicates with postman
//execution flow
//postman -> controller -> service -> repository -> database
@RestController
public class ShopownerController {
	
	@Autowired
	public ShopownerService sserv;
	
	@PostMapping("/addOwner")
	public Shopowner addOwner(@RequestBody Shopowner owner) {
		return sserv.addShopowner(owner);
	}
	
	@GetMapping("/getOwner")
	public List<Shopowner> getOwner() {
		return sserv.getShopowner();
	}
	
	@DeleteMapping("/deleteShopowner/{id}")
	public void deleteowner(@PathVariable long id) {
		sserv.deleteShopowner(id);
	}
}
