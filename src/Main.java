import model.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Timetable timetable = new Timetable();
        timetable.generateTimetable();

        BookingSystem system = new BookingSystem(timetable);

        // MEMBERS
        system.addMember(new Member(1, "John"));
        system.addMember(new Member(2, "Alice"));
        system.addMember(new Member(3, "Bob"));
        system.addMember(new Member(4, "Emma"));
        system.addMember(new Member(5, "David"));
        system.addMember(new Member(6, "Sophia"));
        system.addMember(new Member(7, "Liam"));
        system.addMember(new Member(8, "Olivia"));
        system.addMember(new Member(9, "Noah"));
        system.addMember(new Member(10, "Ava"));

        // AUTO BOOKINGS + REVIEWS (UNCHANGED)
        int lessonIdMonth1 = 1;
        int lessonIdMonth2 = 25;

        for (Member m : system.getMembers()) {
            system.bookLesson(m.getId(), lessonIdMonth1++);
            system.bookLesson(m.getId(), lessonIdMonth2++);
        }

        for (int i = 1; i <= 20; i++) {
            if (system.findBookingById(i) != null) {
                system.attendLesson(i, "Auto review " + i, 4);
            }
        }

        // MENU
        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Book Lesson");
            System.out.println("2. Change/Cancel Booking");
            System.out.println("3. Attend Lesson");
            System.out.println("4. Monthly Report");
            System.out.println("5. Champion Report");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    system.displayMembers();
                    System.out.print("Enter Member ID: ");
                    int mId = sc.nextInt();

                    System.out.println("1. Search by Day");
                    System.out.println("2. Search by Exercise Type");
                    int option = sc.nextInt();

                    List<Lesson> lessons;

                    if (option == 1) {
                        System.out.println("Available Days: Saturday, Sunday");
                        System.out.print("Enter Day: ");
                        String day = sc.next().toUpperCase();
                        lessons = timetable.getLessonsByDay(day);
                    } else {
                        System.out.println("Available Types: YOGA, ZUMBA, AQUACISE, BOX_FIT");
                        System.out.print("Enter Exercise Type: ");
                        String type = sc.next().trim().toUpperCase();
                        lessons = timetable.getLessonsByType(type);
                    }

                    system.displayLessons(lessons);

                    System.out.print("Enter Lesson ID: ");
                    system.bookLesson(mId, sc.nextInt());
                    break;

                case 2:
                    system.displayBookings();

                    System.out.print("Enter Booking ID: ");
                    int bId = sc.nextInt();

                    if (system.findBookingById(bId) == null) {
                        System.out.println("Invalid Booking ID!");
                        break;
                    }

                    System.out.println("1. Change");
                    System.out.println("2. Cancel");
                    int opt = sc.nextInt();

                    if (opt == 1) {
                        System.out.println("Available Days: Saturday, Sunday");
                        System.out.print("Enter Day: ");
                        List<Lesson> lessons2 = timetable.getLessonsByDay(sc.next().toUpperCase());
                        system.displayLessons(lessons2);

                        System.out.print("Enter New Lesson ID: ");
                        system.changeBooking(bId, sc.nextInt());
                    } else {
                        system.cancelBooking(bId);
                    }
                    break;

                case 3:
                    system.displayBookings();
                    System.out.print("Enter Booking ID: ");
                    int bookingId = sc.nextInt();
                    if (system.findBookingById(bookingId) == null) {
                        System.out.println("Invalid Booking ID!");
                        break;
                    }
                    sc.nextLine();
                    System.out.print("Enter Review: ");
                    String review = sc.nextLine();
                    int rating;
                    do {
                        System.out.print("Enter Rating (1-5): ");
                        rating = sc.nextInt();

                        if (rating < 1 || rating > 5) {
                            System.out.println("Invalid rating! Try again.");
                        }

                    } while (rating < 1 || rating > 5);

                    system.attendLesson(bookingId, review, rating);
                    break;

                case 4:
                    System.out.print("Enter Month (1 or 2): ");
                    system.generateMonthlyReport(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter Month (1 or 2): ");
                    system.generateChampionReport(sc.nextInt());
                    break;

                case 0:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}