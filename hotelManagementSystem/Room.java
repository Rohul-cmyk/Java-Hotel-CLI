package hotelManagementSystem;

public class Room {
	int roomNumber;
	String type;
	boolean isBooked;
	double pricePerNight;

	public Room(int number, String type, boolean isBooked, double price) {
		roomNumber = number;
		this.type = type;
		this.isBooked = isBooked;
		pricePerNight = price;
	}

	public void displayRoom() {
		String typeStr = switch (this.type) {
		case "S" -> "Single";
		case "D" -> "Double";
		case "DD" -> "Deluxe";
		default -> "Unknown";
		};

		System.out.println("Room number: " + this.roomNumber);
		System.out.println("Room type: " + typeStr);
		System.out.println("Availability: " + (this.isBooked ? "Booked" : "Available"));
		System.out.println("Room price per night: " + this.pricePerNight);
	}
}
