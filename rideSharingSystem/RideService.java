package com.rideSharingSystem;

public class RideService {

	public Ride bookRide(Ride ride) {

		Driver driver = ride.driver;
		Customer customer = ride.customer;

		if (driver.isAvailable() && driver.getCity().equalsIgnoreCase(customer.getPickupCity())) {
			driver.setAvailable(false);
			ride.calculateFare();
			ride.updateStutus("On Ride");
			return ride;
		} else {
			System.out.println("Ride booking failed !!!");
			System.out.println("Driver Not available or city mismatch.");
			return null;
		}

	}

}
