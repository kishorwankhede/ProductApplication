package com.nimaptask.nimapapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nimaptask.nimapapi.model.Category;

public interface categoryRepository extends JpaRepository<Category,Integer> {

}
