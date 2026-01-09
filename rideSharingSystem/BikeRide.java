package com.rideSharingSystem;

public class BikeRide extends Ride {

	public BikeRide(Customer customer, Driver driver, double distance) {
		super(customer, driver, distance);
	}

	@Override
	public void calculateFare() {
		fare = distance * 8;
	}

}
