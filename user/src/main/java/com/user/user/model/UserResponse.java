package com.user.user.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.user.user.asset.Asset;

@JsonPropertyOrder({
	"id",
	"name",
	"age",
	"balances",
	"createdDate",
	"asset"
})
public class UserResponse {

	private Long id;
	private String name;
	private int age;
	private double balances;
	private LocalDateTime createdDate;
	private Asset asset;

	// No-args constructor
	public UserResponse() {
	}

	public UserResponse(User user, Asset asset) {
		this.id = user.getId();
		this.name = user.getName();
		this.age = user.getAge();
		this.balances = user.getBalances();
		this.createdDate = user.getCreatedDate();
		this.asset = asset; // Initialized directly as requested
	}

	public UserResponse(Long id, String name, int age, double balances, LocalDateTime createdDate,
			Asset asset) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.balances = balances;
		this.createdDate = createdDate;
		this.asset = asset;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public double getBalances() {
		return balances;
	}

	public void setBalances(double balances) {
		this.balances = balances;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public Asset getAsset() {
		return asset;
	}

	public void setAsset(Asset asset) {
		this.asset = asset;
	}
}
