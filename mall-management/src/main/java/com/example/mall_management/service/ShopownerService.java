package com.example.mall_management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mall_management.entity.Shopowner;
import com.example.mall_management.repository.ShopownerRepo;

@Service
public class ShopownerService {
	
	//insert,delete,retrieve,update
	@Autowired
	public ShopownerRepo srepo;
	
	//inserting data
	public Shopowner addShopowner(Shopowner owner) {
		return srepo.save(owner);
	}
	
	//get data
	public List<Shopowner> getShopowner() {
		return srepo.findAll();
	}
	
	//delete data
	public void deleteShopowner(long id) {
	    try {
	        if(!srepo.existsById(id)) {
	            System.out.println("Shopowner with ID " + id + " does not exist");
	            return;
	        }
	        srepo.deleteById(id);
	        System.out.println("Shopowner deleted successfully: " + id);
	    } catch (Exception e) {
	        e.printStackTrace();  // This will print the exact error in your console
	        throw e;              // rethrow to see it in Postman
	    }
	}



}
