package com.reservation.myapp;

import java.text.SimpleDateFormat;
import java.util.*;

public class Booking {
    String name;
    int busNum;
    Date bookingDate;

    Booking() {
        Scanner S = new Scanner(System.in);
        System.out.println("Enter your Name: ");
        name = S.nextLine();
        System.out.println("Enter the no of bus do you want: ");
        busNum = S.nextInt();
        S.nextLine();
        try {
            System.out.println("Enter a date for your journey: dd-MM-yyyy");
            String date = S.nextLine();
            SimpleDateFormat d = new SimpleDateFormat("dd-MM-yyyy");
            bookingDate = d.parse(date);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getNum() {
        return busNum;
    }

    public Date getDate() {
        return bookingDate;
    }

    public boolean isAvailable(ArrayList<Bus> buses, ArrayList<Booking> bookings) {
        int capacity = 0, booked = 0;
        for (Bus b : buses) {
            if (b.getNum() == this.getNum())
                capacity = b.getCap();
        }

        for (Booking b : bookings) {
            if (b.getNum() == this.getNum() && b.getDate().equals(this.getDate())) {
                booked++;
            }
        }

        return capacity > booked ? true : false;
    }
}
