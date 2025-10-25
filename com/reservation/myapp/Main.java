package com.reservation.myapp;
import java.util.*;

public class Main {
    public void startApp() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Bus> buses = new ArrayList<Bus>();
        ArrayList<Booking> bookings = new ArrayList<Booking>();

        buses.add(new Bus(1, 5, true));
        buses.add(new Bus(2, 6, true));
        buses.add(new Bus(3, 1, true));

        for (Bus b : buses) {
            System.out.print(
                    b.getNum() + " - Bus Number\t" + b.getCap() + " - Bus Capacity " + "(" + b.getAc() + ")");
            System.out.println("\n");
        }
        int userInput = 1;
        while (userInput == 1) {
            System.out.println("\nEnter 1 to Booking and 2 to exit.\n");
            userInput = scanner.nextInt();
            if (userInput == 1) {
                Booking book = new Booking();
                if(book.isAvailable(buses, bookings)){
                    bookings.add(book);
                    System.out.println("\n'Booking is confirmed'\n");
                }
                else
                    System.out.println("\n'Sorry! Bus is full. Try another bus or date.'\n");
                
            }
        }
    }
}
