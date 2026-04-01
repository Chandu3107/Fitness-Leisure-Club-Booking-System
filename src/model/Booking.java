package model;

public class Booking {

    private int b_Id;
    private Member user;
    private Lesson lesson;
    private BookingStatus status;
    private Review review;

    // Constructor
    public Booking(int b_Id, Member user, Lesson lesson) {
        this.b_Id = b_Id;
        this.user = user;
        this.lesson = lesson;
        this.status = BookingStatus.BOOKED;
    }

    // Getters
    public int getId() {
        return b_Id;
    }

    public Member getUser() {
        return user;
    }

    public Lesson getLesson() {
        return lesson;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public Review getReview() {
        return review;
    }

    // 🔁 CHANGE BOOKING
    public boolean changeLesson(Lesson newLesson) {


        if (status == BookingStatus.CANCELLED) {
            return false;
        }

        // Check capacity
        if (!newLesson.hasSpace()) {
            return false;
        }

        // Release old lesson slot
        lesson.removeBooking(this);

        // Assign new lesson
        this.lesson = newLesson;
        newLesson.addBooking(this);

        status = BookingStatus.CHANGED;
        return true;
    }

    public boolean cancelBooking() {

        // Already cancelled
        if (status == BookingStatus.CANCELLED) {
            return false;
        }

        // Release slot
        lesson.removeBooking(this);

        status = BookingStatus.CANCELLED;
        return true;
    }

    public boolean attendLesson(String comment, int rating) {

        if (status != BookingStatus.BOOKED && status != BookingStatus.CHANGED) {
            return false;
        }

        // Validate rating
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }

        this.review = new Review(comment, rating);
        status = BookingStatus.ATTENDED;

        return true;
    }

    // 🔍 Useful for printing (CLI / report / video)
    @Override
    public String toString() {
        return "Booking ID: " + b_Id +
                " | Member: " + user.getName() +
                " | Lesson: " + lesson.getExerciseType() +
                " (" + lesson.getDay() + " " + lesson.getTimeSlot() + ")" +
                " | Status: " + status;
    }
}