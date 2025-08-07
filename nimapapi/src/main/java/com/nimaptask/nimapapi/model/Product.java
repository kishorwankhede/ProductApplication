package com.nimaptask.nimapapi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Product")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Product {
   @Id
   @GeneratedValue(strategy=GenerationType.AUTO)
   private Integer id;

   @Column(name="prod_name")
   private String pname;

   @Column(name="description")
   private String description;

   @Column(name="price")
   private float price;

   @ManyToOne
   @JoinColumn(name = "category_id") 
   private Category category;

   // Getters and Setters
   public Integer getId() { return id; }
   public void setId(Integer id) { this.id = id; }

   public String getPname() { return pname; }
   public void setPname(String pname) { this.pname = pname; }

   public String getDescription() { return description; }
   public void setDescription(String description) { this.description = description; }

   public float getPrice() { return price; }
   public void setPrice(float price) { this.price = price; }

   public Category getCategory() { return category; }
   public void setCategory(Category category) { this.category = category; }
}
