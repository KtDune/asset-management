package com.user.user.asset;

import java.time.LocalDate;

public class Asset {

	private Long id;
	private String types;
	private String name;
	private double price;
	private LocalDate createdDate;

	public Asset(Long id, String types, String name, double price, LocalDate createdDate) {
		this.id = id;
		this.types = types;
		this.name = name;
		this.price = price;
		this.createdDate = createdDate;
	}

	public Asset() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTypes() {
		return types;
	}

	public void setTypes(String types) {
		this.types = types;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public LocalDate getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}
}