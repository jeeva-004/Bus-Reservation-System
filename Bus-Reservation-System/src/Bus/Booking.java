package Bus;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Booking {
	private String passangerName;
	private int busNo;
	private Date date;

	Scanner scan = new Scanner(System.in);

	Booking(){
		System.out.println("Enter your name: ");
		passangerName = scan.next();
		System.out.println("Enter your bus number: ");
		busNo = scan.nextInt();
		System.out.println("Enter a date when you want to book (dd-MM-yyyy)");
		String dateInput = scan.next();
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		
		try {
			date = dateFormat.parse(dateInput);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			
		System.out.println("hi "+passangerName+". You have booked bus number: "+busNo+" on "+date);
	}
	
	public int getBusNo() {
		return busNo;
	}
	
	public Date getDate() {
		return date;
	}
	
	
	
	public boolean isAvailable(ArrayList<Bus> buses, ArrayList<Booking> bookings) {
		
		int capacity = 0;
		
		for (Bus b: buses) {
			if(b.getBusNo()==busNo)
				capacity = b.getCapacity();
		}
		
		int bookingsCount = 0;
		
		for(Booking b: bookings) {
			if(b.getBusNo()==busNo && b.getDate().equals(date))
				bookingsCount++;
		}
		
		return capacity>bookingsCount?true:false;
	}
}
