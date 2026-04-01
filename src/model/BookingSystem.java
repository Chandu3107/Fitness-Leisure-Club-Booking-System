package model;

import java.util.*;

public class BookingSystem {

    private List<Member> members;
    private List<Booking> bookings;
    private Timetable timetable;

    private int bookingCounter = 1;

    public BookingSystem(Timetable timetable) {
        this.members = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.timetable = timetable;
    }

    // ================= MEMBER =================
    public void addMember(Member member) {
        members.add(member);
    }

    public void displayMembers() {
        System.out.println("\n--- Members ---");
        for (Member m : members) {
            System.out.println("ID: " + m.getId() + " | Name: " + m.getName());
        }
    }

    private Member findMember(int id) {
        for (Member m : members) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    private Lesson findLesson(int id) {
        for (Lesson l : timetable.getAllLessons()) {
            if (l.getId() == id) return l;
        }
        return null;
    }

    private Booking findBooking(int id) {
        for (Booking b : bookings) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    public Booking findBookingById(int id) {
        return findBooking(id);
    }

    // ================= DISPLAY =================
    public void displayLessons(List<Lesson> lessons) {
        System.out.println("\n--- Available Lessons ---");
        for (Lesson l : lessons) {
            System.out.println(
                    "ID: " + l.getId() +
                            " | Week: " + l.getWeek() +
                            " | " + l.getDay() +
                            " | " + l.getTimeSlot() +
                            " | " + l.getExerciseType() +
                            " | Price: " + l.getPrice()
            );
        }
    }

    public void displayBookings() {
        System.out.println("\n--- Bookings ---");

        for (Booking b : bookings) {
            if (b.getStatus() == BookingStatus.BOOKED ||
                    b.getStatus() == BookingStatus.CHANGED) {
                System.out.println(
                        "Booking ID: " + b.getId() +
                                " | Member: " + b.getUser().getName() +
                                " | Lesson: " + b.getLesson().getExerciseType() +
                                " | " + b.getLesson().getDay() +
                                " " + b.getLesson().getTimeSlot() +
                                " | Status: " + b.getStatus()
                );
            }
        }
    }

    // ================= BOOK =================
    public void bookLesson(int memberId, int lessonId) {

        Member member = findMember(memberId);
        Lesson lesson = findLesson(lessonId);

        if (member == null || lesson == null) {
            System.out.println("Invalid Member or Lesson ID");
            return;
        }

        // Duplicate check
        for (Booking b : member.getBookings()) {
            if (b.getLesson().getId() == lessonId &&
                    b.getStatus() != BookingStatus.CANCELLED) {

                System.out.println("Duplicate booking not allowed!");
                return;
            }
        }

        // Time conflict check
        for (Booking b : member.getBookings()) {
            Lesson l = b.getLesson();

            if (l.getDay().equalsIgnoreCase(lesson.getDay()) &&
                    l.getTimeSlot().equalsIgnoreCase(lesson.getTimeSlot()) &&
                    b.getStatus() != BookingStatus.CANCELLED) {

                System.out.println("Time conflict! Cannot book.");
                return;
            }
        }

        // Capacity check
        if (!lesson.hasSpace()) {
            System.out.println("Lesson is full!");
            return;
        }

        Booking booking = new Booking(bookingCounter++, member, lesson);

        bookings.add(booking);
        member.addBooking(booking);
        lesson.addBooking(booking);

        System.out.println("Booking successful! Booking ID: " + booking.getId());
    }

    // ================= CHANGE =================
    public void changeBooking(int bookingId, int newLessonId) {

        Booking booking = findBooking(bookingId);
        Lesson newLesson = findLesson(newLessonId);

        if (booking == null || newLesson == null) {
            System.out.println("Invalid Booking or Lesson ID");
            return;
        }

        Member member = booking.getUser();

        // Time conflict check
        for (Booking b : member.getBookings()) {
            if (b.getId() != bookingId &&
                    b.getLesson().getDay().equalsIgnoreCase(newLesson.getDay()) &&
                    b.getLesson().getTimeSlot().equalsIgnoreCase(newLesson.getTimeSlot()) &&
                    b.getStatus() != BookingStatus.CANCELLED) {

                System.out.println("Time conflict! Change failed.");
                return;
            }
        }

        boolean success = booking.changeLesson(newLesson);

        if (success) {
            System.out.println("Booking changed successfully!");
        } else {
            System.out.println("Change failed (lesson full).");
        }
    }

    // ================= CANCEL =================
    public void cancelBooking(int bookingId) {

        Booking booking = findBooking(bookingId);

        if (booking == null) {
            System.out.println("Invalid Booking ID");
            return;
        }

        boolean success = booking.cancelBooking();

        if (success) {
            System.out.println("Booking cancelled successfully!");
        } else {
            System.out.println("Cancel failed.");
        }
    }

    // ================= ATTEND =================
    public void attendLesson(int bookingId, String reviewText, int rating) {

        Booking booking = findBooking(bookingId);

        if (booking == null) {
            System.out.println("Invalid Booking ID");
            return;
        }

        // ✅ FIX: rating validation
        if (rating < 1 || rating > 5) {
            System.out.println("Invalid rating! Must be between 1 and 5.");
            return;
        }

        boolean success = booking.attendLesson(reviewText, rating);

        if (success) {
            System.out.println("Lesson attended and review added!");
        } else {
            System.out.println("Cannot attend this booking.");
        }
    }

    // ================= REPORT =================
    public void generateMonthlyReport(int month) {
        Report report = new Report();
        report.generateMonthlyLessonReport(timetable.getAllLessons(), month);
    }

    public void generateChampionReport(int month) {
        Report report = new Report();
        report.generateChampionReport(timetable.getAllLessons(), month);
    }

    public List<Member> getMembers() {
        return members;
    }
}