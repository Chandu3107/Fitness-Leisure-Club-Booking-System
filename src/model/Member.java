package model;

import java.util.List;
import java.util.ArrayList;

public class Member {
    private int m_Id;
    private String name;
    private List<Booking> bookings;

    public Member(int m_Id, String name) {
        this.m_Id = m_Id;
        this.name = name;
        this.bookings = new ArrayList<>();
    }

    public int getId() {
        return m_Id;
    }

    public String getName() {
        return name;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }
}