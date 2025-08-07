package com.nimaptask.nimapapi.service;

import java.util.List;

import com.nimaptask.nimapapi.model.Product;

public interface prod_Service {
	

public Product addProduct(Product product);

//public List<Product> getAllProduct();
public Product updateProd(Integer id,Product updatedProduct);
public boolean deleteProd(Integer id);
}
