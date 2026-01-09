package com.rideSharingSystem;

public class Customer {
	private String name;
	private String pickupCity;

	public Customer(String name, String pickupCity) {
		super();
		this.name = name;
		this.pickupCity = pickupCity;
	}

	public String getName() {
		return name;
	}

	public String getPickupCity() {
		return pickupCity;
	}

}
