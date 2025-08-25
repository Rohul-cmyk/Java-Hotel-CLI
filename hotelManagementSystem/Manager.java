package hotelManagementSystem;

import java.util.Scanner;

public class Manager {
	static final int max = 50;
	static int customerCount = 0;
	static int count = 0;
	Scanner input;
	Room rooms[] = new Room[max];
	Customer[] customers = new Customer[max];

	public Manager(Scanner input) {
		this.input = input;
	}

	public void addRoom() {
		System.out.println("Enter room number: ");
		int number = input.nextInt();
		System.out.println("Enter room type:\nS. Single\nD. Double\nDD. Deluxe");
		String type = input.next().toUpperCase();
		if (!((type.equals("S")) || (type.equals("D")) || (type.equals("DD")))) {
			System.out.println("Invalid room type, please re enter valid room type.");
		}
		input.nextLine();
		System.out.print("Is this room booked\n1. Yes\n0. No");
		boolean isBooked = input.nextBoolean();
		System.out.println("Enter per night price for this room: ");
		double price = input.nextDouble();
		Room room = new Room(number, type, isBooked, price);
		rooms[count++] = room;
	}

	public void bookRoom() {
		System.out.println("Enter room number to book that room: ");
		int number = input.nextInt();
		boolean found = false;
		for (int i = 0; i < count; i++) {
			if (rooms[i].roomNumber == number) {
				if (!(rooms[i].isBooked)) {
					System.out.println("Room with following details has successfully booked.");
					rooms[i].displayRoom();
					rooms[i].isBooked = true;
					input.nextLine();
					System.out.println("Now enter customer details, what is his/her name: ");
					String name = input.nextLine();
					System.out.println("Enter phone number: ");
					String phoneNumber = input.nextLine();
					System.out.println("Enter CNIC number: ");
					String cnic = input.nextLine();
					int roomNumber = rooms[i].roomNumber;
					customers[customerCount++] = new Customer(name, phoneNumber, cnic, roomNumber);
					System.out
							.println("Room" + customers[i].roomNumber + "booked successfully for" + customers[i].name);
					found = true;
				} else {
					System.out.println("This room is already booked");
				}

			}
		}
		if (!found) {
			System.out.println("Invalid room number.");
		}

	}

	public void displayAllBookings() {
		for (int i = 0; i < count; i++) {
			customers[i].displayOneCustomer();
		}

	}

	public void displayAllRooms() {
		for (int i = 0; i < count; i++) {
			rooms[i].displayRoom();
		}

	}

	public void searchBookingByRoomNumber() {
		System.out.println("Enter room number: ");
		int number = input.nextInt();
		boolean found = false;
		for (int i = 0; i < count; i++) {
			if (customers[i].roomNumber == number) {
				System.out.println("This room is booked.");
				customers[i].displayOneCustomer();
				found = true;
			}
		}
		if (!found) {
			System.out.println("This room is not booked.");
		}
	}

	public void searchRoomByType() {
		System.out.println("Enter room type out of these:\nS. Single\nD. Double\nDD. Deluxe:");
		String type = input.next().toUpperCase();
		for (int i = 0; i < count; i++) {
			if (rooms[i].type.equals(type)) {
				rooms[i].displayRoom();
			}
		}
	}

	public void vacateRoom() {
		System.out.println("Enter room number to vacate that: ");
		int number = input.nextInt();
		boolean found = false;
		for (int i = 0; i < count; i++) {
			if (rooms[i].roomNumber == number) {
				rooms[i].isBooked = false;
				found = true;
			}
		}
		if (!found) {
			System.out.println("Invalid room number.");
		}

	}

}
