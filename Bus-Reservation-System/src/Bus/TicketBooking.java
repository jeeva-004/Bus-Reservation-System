package Bus;
import java.util.ArrayList;
import java.util.Scanner;
public class TicketBooking {

	public static void main(String[] args) {
		
		ArrayList<Bus> buses = new ArrayList<Bus>();
		ArrayList<Booking> bookings = new ArrayList<Booking>();
		
		//initialize buses and its details
		buses.add(new Bus(1, true, 1));
		buses.add(new Bus(2, false, 3));
		buses.add(new Bus(3, true, 3));
		
		//display the details for each bus
		for (Bus b: buses) {
			b.displayBusInfo();
		}
		
		
		//actual ticket booking process begin
		int userInput = 1;
		Scanner scan = new Scanner(System.in);
		
		while(userInput==1) {
			System.out.println("Enter 1 to booking or 2 to exit");
			userInput=scan.nextInt();
			
			if(userInput==1) {
				Booking book = new Booking();
				if(book.isAvailable(buses, bookings)) {
					bookings.add(book);
					System.out.println("your booking is confirmed!");
				}
				else
					System.out.println("Bus is full. Try another bus or date.");
			
			}
			else {
				System.out.println("Thanks for visiting our site!");
			}
		}
		
		
	}

}
