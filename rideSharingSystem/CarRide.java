package com.rideSharingSystem;

public class CarRide extends Ride {

	public CarRide(Customer customer, Driver driver, double distance) {
		super(customer, driver, distance);
	}

	@Override
	public void calculateFare() {
		fare = distance * 15;
	}

}
