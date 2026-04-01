package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BookingSystemTest {

    private BookingSystem system;
    private Timetable timetable;
    private Member member;

    @BeforeEach
    void setup() {
        timetable = new Timetable();
        timetable.generateTimetable();

        system = new BookingSystem(timetable);

        member = new Member(1, "TestUser");
        system.addMember(member);
    }
    @Test
    void testSuccessfulBooking() {
        system.bookLesson(1, 1);

        assertEquals(1, member.getBookings().size());
        assertEquals(BookingStatus.BOOKED, member.getBookings().get(0).getStatus());
    }
    @Test
    void testDuplicateBookingNotAllowed() {
        system.bookLesson(1, 1);
        system.bookLesson(1, 1);

        assertEquals(1, member.getBookings().size());
    }
    @Test
    void testLessonCapacityLimit() {

        // Add 4 members
        for (int i = 1; i <= 4; i++) {
            Member m = new Member(i, "M" + i);
            system.addMember(m);
            system.bookLesson(i, 1);
        }
        Member extra = new Member(5, "Extra");
        system.addMember(extra);
        system.bookLesson(5, 1);

        assertEquals(0, extra.getBookings().size());
    }
    @Test
    void testCancelBooking() {
        system.bookLesson(1, 1);

        Booking b = member.getBookings().get(0);
        system.cancelBooking(b.getId());

        assertEquals(BookingStatus.CANCELLED, b.getStatus());
    }
    @Test
    void testAttendLesson() {
        system.bookLesson(1, 1);

        Booking b = member.getBookings().get(0);
        system.attendLesson(b.getId(), "Good class", 5);

        assertEquals(BookingStatus.ATTENDED, b.getStatus());
        assertNotNull(b.getReview());
        assertEquals(5, b.getReview().getRating());
    }
}