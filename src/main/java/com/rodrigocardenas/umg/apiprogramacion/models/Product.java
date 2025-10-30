package com.rodrigocardenas.umg.apiprogramacion.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "PRODUCTS")
public class Product {

	@Id
	@SequenceGenerator(name = "product_seq", sequenceName = "PRODUCT_SEQ", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
	@Column(name = "PRODUCT_ID")
	private Integer product_id;

	@Column(name = "NAME", nullable = false, length = 150)
	private String name;

	@Column(name = "PRICE")
	private Float price;

	@Column(name = "ACTIVE", length = 1)
	private String active;

	public Product() {
	}

	public Product(String name, Float price, String active) {
		this.name = name;
		this.price = price;
		this.active = active;
	}

	public Integer getProduct_id() {
		return product_id;
	}

	public void setProduct_id(Integer product_id) {
		this.product_id = product_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Float getPrice() {
		return price;
	}

	public void setPrice(Float price) {
		this.price = price;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}
}





