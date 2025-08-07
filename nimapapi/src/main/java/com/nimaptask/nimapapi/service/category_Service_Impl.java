package com.nimaptask.nimapapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.nimaptask.nimapapi.model.Category;
import com.nimaptask.nimapapi.repository.categoryRepository;

@Service
public class category_Service_Impl implements category_Service {

	@Autowired
	categoryRepository cr;

	@Override
	public Category addCategory(Category c) {
		return cr.save(c);
	}

	public Page<Category> getAllCategories(int page, int size) {
		return cr.findAll(PageRequest.of(page, size));
	}

	public Category getCategorybyId(Integer cid) {
			return cr.getById(cid);
	}

	public Category updatecategory(Integer cid, Category cat) {
		Category c = cr.getById(cid);
		c.setCname(cat.getCname());
		return cr.save(c);
	}

	public boolean deletecategory(Integer cid) {

		if (cr.existsById(cid)) {
			cr.deleteById(cid);
			return true;
		} else {
			return false;
		}
	}

}
