package hotelManagementSystem;

import java.util.Scanner;

public class Hotel {
	public static Scanner input = new Scanner(System.in);

	public static void main(String[] args) {
		Manager Ali = new Manager(input);
		System.out.println("Welcome to Prince Palace Hotel.");
		int choice = 0;
		do {
			System.out.println("1. Add Room");
			System.out.println("2. Display All Rooms");
			System.out.println("3. Book Room");
			System.out.println("4. Vacate Room");
			System.out.println("5. Search Room by Type");
			System.out.println("6. Display All Bookings");
			System.out.println("7. Search Booking By Room Number.");
			System.out.println("8. Exit");
			choice = input.nextInt();
			switch (choice) {
			case 1:
				Ali.addRoom();
				break;
			case 2:
				Ali.displayAllRooms();
				break;
			case 3:
				Ali.bookRoom();
				break;
			case 4:
				Ali.vacateRoom();
				break;
			case 5:
				Ali.searchRoomByType();
				break;
			case 6:
				Ali.displayAllBookings();
				break;
			case 7:
				Ali.searchBookingByRoomNumber();
				break;
			case 8:
				System.out.println("Program closed successfully.");
				break;
			default:
				System.out.println("Invalid choice.");
				break;
			}

		} while (choice != 6);

	}

}
