package com.nimaptask.nimapapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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
import com.nimaptask.nimapapi.service.category_Service_Impl;

@RestController
@RequestMapping("/api/PMS")

public class category_controller {
	@Autowired
	category_Service_Impl categoryService;

	// for add
	@PostMapping("/addcategory")
	public ResponseEntity addCategory(@RequestBody Category category) {
		Category c = categoryService.addCategory(category);
		return new ResponseEntity<>(c, HttpStatus.CREATED);

	}

	@GetMapping("/getAllCategory")
	public ResponseEntity<Page<Category>> getAllCategory(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "3") int size) {

		Page<Category> c = categoryService.getAllCategories(page, size);
		return new ResponseEntity<>(c, HttpStatus.OK);
	}

	@GetMapping("/getCategorybyId/{cid}")
	public ResponseEntity<Category> getCategorybyId(@PathVariable("cid") Integer cid) {
		Category c = categoryService.getCategorybyId(cid);
		return new ResponseEntity<>(c, HttpStatus.OK);
	}

	// for update the category
	@PutMapping("/updatecategory/{cid}")
	public ResponseEntity updatecategory(@PathVariable("cid") Integer cid, @RequestBody Category cat) {
		Category cry = categoryService.updatecategory(cid, cat);
		return new ResponseEntity<>(cry, HttpStatus.OK);

	}

	// for delete

	@DeleteMapping("/deleteCategory/{cid}")
	public ResponseEntity deleteCategory(@PathVariable("cid") Integer cid) {
		if (categoryService.deletecategory(cid))
			return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
		else
			return new ResponseEntity<>("category Not Deleted", HttpStatus.NOT_FOUND);

	}

}
