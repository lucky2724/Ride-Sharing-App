package com.rideSharingSystem;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your Name (Customer) : ");
		String name = sc.nextLine();

		Driver driver = new Driver("Ashish Nehra", "Hyderabad", true);
		Customer customer = new Customer(name, "hyderabad");

		System.out.println("Enter Distance in Km : ");
		double distance = sc.nextDouble();

		System.out.println("Choose Ride Type : ");
		System.out.println("1.Car Ride");
		System.out.println("2.Bike Ride");

		System.out.println("Enter Your Choice (1 or 2) : ");
		int choice = sc.nextInt();

		Ride ride = null;

		switch (choice) {
		case 1:
			ride = new CarRide(customer, driver, distance);
			break;
		case 2:
			ride = new BikeRide(customer, driver, distance);
			break;
		default:
			System.out.println("Invalid Choice !!");
			break;
		}

		RideService service = new RideService();
		Ride bookedRide = service.bookRide(ride);

		if (bookedRide != null) {
			bookedRide.updateStutus("Completed");
			bookedRide.show();
		}

		sc.close();

	}
}
