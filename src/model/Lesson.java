package model;

import java.util.List;
import java.util.ArrayList;

public class Lesson {
    private int l_Id;
    private int week;
    private String exerciseType;
    private String day;
    private String time_slot;
    private double price;
    private int capacity = 4;
    private List<Booking> bookings;

    public Lesson(int l_Id, int week, String exerciseType, String day, String time_slot, double price) {
        this.l_Id = l_Id;
        this.week = week;
        this.exerciseType = exerciseType;
        this.day = day;
        this.time_slot = time_slot;
        this.price = price;
        this.bookings = new ArrayList<>();
    }

    public int getId() {
        return l_Id;
    }

    public int getWeek() {
        return week;
    }

    public String getExerciseType() {
        return exerciseType;
    }

    public String getDay() {
        return day;
    }

    public String getTimeSlot() {
        return time_slot;
    }

    public double getPrice() {
        return price;
    }

    public boolean hasSpace() {
        return bookings.size() < capacity;
    }

    public void addBooking(Booking booking) {
        if (hasSpace()) {
            bookings.add(booking);
        }
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }

    public double getAverageRating() {
        int total = 0;
        int count = 0;

        for (Booking b : bookings) {
            if (b.getReview() != null && b.getStatus() == BookingStatus.ATTENDED) {
                total += b.getReview().getRating();
                count++;
            }
        }

        return count == 0 ? 0 : (double) total / count;
    }

    public int getAttendedCount() {
        int count = 0;
        for (Booking b : bookings) {
            if (b.getStatus() == BookingStatus.ATTENDED) {
                count++;
            }
        }
        return count;
    }
}