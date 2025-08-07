package com.nimaptask.nimapapi.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

//import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.nimaptask.nimapapi.model.Category;
import com.nimaptask.nimapapi.model.Product;
import com.nimaptask.nimapapi.repository.categoryRepository;
import com.nimaptask.nimapapi.repository.prodRepository;
@Service

public class prod_Service_Impl implements prod_Service {

    @Autowired
    private prodRepository pr;

    @Autowired
    private categoryRepository cr;

    
    // this is for add product
    @Override
    public Product addProduct(Product product) {
        // Safely set category (can be null)
        return pr.save(product);
    }


    
	
    //this for getall product 
    public Page<Product> getAllProducts(int page, int size)
    {
    	Pageable pageable = PageRequest.of(page, size); 
    	return pr.findAll(pageable);
    }
    
    
    
	// this is for get product by id
	public Product getProductbyId(Integer id) {
		// TODO Auto-generated method stub
		return pr.getById(id);
		
	}
	
	
	//for the upd product
	public Product updateProd(Integer id,Product updatedProd) {
		Product p=pr.getById(id);
		p.setPname(updatedProd.getPname());
		p.setDescription(updatedProd.getDescription());
		p.setPrice(updatedProd.getPrice());
		// TODO Auto-generated method stub
		return pr.save(p);
	}

	
	//delete product
	public boolean deleteProd(Integer id) {
		// TODO Auto-generated method stub
		
		if(pr.existsById(id)) {
            pr.deleteById(id);
            return true;
        } else {
            return false;
        }
	}






	

}
