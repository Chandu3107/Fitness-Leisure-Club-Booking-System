package model;

import java.util.*;

public class Report {

    public void generateMonthlyLessonReport(List<Lesson> lessons, int month) {
        System.out.println("\n===== Monthly Lesson Report (Month " + month + ") =====");

        for (Lesson lesson : lessons) {

            if ((month == 1 && lesson.getWeek() <= 4) ||
                    (month == 2 && lesson.getWeek() > 4)) {

                int attendedCount = lesson.getAttendedCount();
                double avgRating = lesson.getAverageRating();
                String avgText;

                if (attendedCount == 0) {
                    avgText = "N/A";
                } else {
                    avgText = String.format("%.2f", avgRating);
                }

                System.out.println(
                        "Week " + lesson.getWeek() + " | " +
                                lesson.getDay() + " | " +
                                lesson.getTimeSlot() + " | " +
                                lesson.getExerciseType() +
                                " | Attended: " + attendedCount +
                                " | Avg Rating: " + avgText
                );
            }
        }
    }
    
    public void generateChampionReport(List<Lesson> lessons, int month) {
        System.out.println("\n===== Monthly Champion Exercise Report (Month " + month + ") =====");

        Map<String, Double> incomeMap = new HashMap<>();

        for (Lesson lesson : lessons) {

            if ((month == 1 && lesson.getWeek() <= 4) ||
                    (month == 2 && lesson.getWeek() > 4)) {

                int attended = lesson.getAttendedCount();
                double income = attended * lesson.getPrice();

                String type = lesson.getExerciseType();

                incomeMap.put(type, incomeMap.getOrDefault(type, 0.0) + income);
            }
        }

        double maxIncome = 0;
        String champion = "";

        for (String type : incomeMap.keySet()) {
            double income = incomeMap.get(type);

            System.out.println(type + " → Total Income: " + String.format("%.2f", income));

            if (income > maxIncome) {
                maxIncome = income;
                champion = type;
            }
        }

        System.out.println("\nChampion Exercise: " + champion +
                " (Income: " + String.format("%.2f", maxIncome) + ")");
    }
}