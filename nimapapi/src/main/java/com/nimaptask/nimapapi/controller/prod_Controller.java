package com.nimaptask.nimapapi.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nimaptask.nimapapi.model.Category;
import com.nimaptask.nimapapi.model.Product;
import com.nimaptask.nimapapi.repository.categoryRepository;
import com.nimaptask.nimapapi.service.prod_Service_Impl;

@RestController
@RequestMapping("/api/PMS")
public class prod_Controller {

    @Autowired
    private prod_Service_Impl prodService;
    @Autowired
    private categoryRepository catRepo;
    
    
    //add 
    @PostMapping("/addProduct/{cid}")
    public ResponseEntity<Product> addProduct(@RequestBody Product prod,@PathVariable("cid") Integer categoryId)
    {
    	Category cat=catRepo.getById(categoryId);
    	prod.setCategory(cat);
        Product saved = prodService.addProduct(prod);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    


	//for getting by Id 
	@GetMapping("/getProductbyId/{id}")
	public ResponseEntity<Product> getProductbyId(@PathVariable("id") Integer id) 
	{
	    Product p = prodService.getProductbyId(id);
	    return new ResponseEntity<>(p, HttpStatus.OK);
	}

    
	


	@GetMapping("/getAllProduct")
	public ResponseEntity<Page<Product>> getProducts( @RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5") int size)
	{
	    Page<Product> result = prodService.getAllProducts(page, size);
	    return new ResponseEntity<>(result, HttpStatus.OK);
	}


	//update
	
	@PutMapping("/update/{id}")
	public ResponseEntity updateProduct(@PathVariable("id") Integer id,@RequestBody Product prod) 
	{
		Product pl=prodService.updateProd(id,prod);
		return new ResponseEntity<>(pl,HttpStatus.OK);
		
	}
	
	
	//delete
	@DeleteMapping("/delete/{id}")
	public ResponseEntity deleteProduct(@PathVariable("id") Integer id) 
	{
		if(prodService.deleteProd(id))
		return new ResponseEntity<>("Deleted Successfully",HttpStatus.OK);
		else
			return new ResponseEntity<>("Product Not Deleted",HttpStatus.NOT_FOUND);
		
	}
	
	

}
