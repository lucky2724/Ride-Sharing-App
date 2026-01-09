package com.rideSharingSystem;

public abstract class Ride {
	public Customer customer;
	public Driver driver;
	public double distance;;
	public double fare;
	public String status;

	public Ride(Customer customer, Driver driver, double distance) {
		super();
		this.customer = customer;
		this.driver = driver;
		this.distance = distance;
		this.status = "Booked";
	}

	public abstract void calculateFare();

	public void updateStutus(String status) {
		this.status = status;
	}

	public void show() {
		System.out.println("===== Trip Details  =====");
		System.out.println("Driver   : " + driver.getName());
		System.out.println("Customer : " + customer.getName());
		System.out.println("Distance : " + distance + " Km");
		System.out.println("Fare     : $" + fare);
		System.out.println("Status   : " + status);
	}

}
