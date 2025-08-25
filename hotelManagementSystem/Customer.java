package hotelManagementSystem;

public class Customer {
	String name;
	String phoneNumber;
	String cnic;
	int roomNumber;

	public Customer(String name, String phoneNumber, String cnic, int number) {
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.cnic = cnic;
		this.roomNumber = number;
	}

	public void displayOneCustomer() {
		System.out.println("Customer name: " + this.name);
		System.out.println("Phone number: " + this.phoneNumber);
		System.out.println("CNIC number: " + this.cnic);
		System.out.println("Room number which is booked: " + this.roomNumber);
	}
}
