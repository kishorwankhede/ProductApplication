package com.nimaptask.nimapapi.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.nimaptask.nimapapi.model.Product;

public interface prodRepository extends JpaRepository<Product, Integer> {
	
}
