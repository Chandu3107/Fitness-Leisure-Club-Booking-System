package model;

import java.util.*;

public class Timetable {
    private List<Lesson> lessons;
    private Map<String, Double> lessonPrices;

    public Timetable() {
        lessons = new ArrayList<>();
        lessonPrices = new HashMap<>();
        initializePrices();
    }

    private void initializePrices() {
        lessonPrices.put("YOGA", 9.50);
        lessonPrices.put("ZUMBA", 12.00);
        lessonPrices.put("AQUACISE", 13.75);
        lessonPrices.put("BOX_FIT", 10.25);
    }

    private double getPrice(String type) {
        if (type == null) return 0;
        return lessonPrices.getOrDefault(type.toUpperCase(), 0.0);
    }

    public void addLesson(Lesson lesson) {
        lessons.add(lesson);
    }

    public List<Lesson> getLessonsByDay(String day) {
        List<Lesson> result = new ArrayList<>();
        for (Lesson l : lessons) {
            if (l.getDay().equalsIgnoreCase(day)) {
                result.add(l);
            }
        }
        return result;
    }

    public List<Lesson> getLessonsByType(String type) {
        List<Lesson> result = new ArrayList<>();
        for (Lesson l : lessons) {
            if (l.getExerciseType().equalsIgnoreCase(type)) {
                result.add(l);
            }
        }
        return result;
    }

    public List<Lesson> getAllLessons() {
        return lessons;
    }

    public void generateTimetable() {
        int id = 1;

        // Week 1
        addLesson(new Lesson(id++, 1, "BOX_FIT", "Saturday", "Morning", getPrice("BOX_FIT")));
        addLesson(new Lesson(id++, 1, "ZUMBA", "Saturday", "Afternoon", getPrice("ZUMBA")));
        addLesson(new Lesson(id++, 1, "YOGA", "Saturday", "Evening", getPrice("YOGA")));

        addLesson(new Lesson(id++, 1, "YOGA", "Sunday", "Morning", getPrice("YOGA")));
        addLesson(new Lesson(id++, 1, "AQUACISE", "Sunday", "Afternoon", getPrice("AQUACISE")));
        addLesson(new Lesson(id++, 1, "ZUMBA", "Sunday", "Evening", getPrice("ZUMBA")));

        // Week 2
        addLesson(new Lesson(id++, 2, "YOGA", "Saturday", "Morning", getPrice("YOGA")));
        addLesson(new Lesson(id++, 2, "BOX_FIT", "Saturday", "Afternoon", getPrice("BOX_FIT")));
        addLesson(new Lesson(id++, 2, "YOGA", "Saturday", "Evening", getPrice("YOGA")));

        addLesson(new Lesson(id++, 2, "AQUACISE", "Sunday", "Morning", getPrice("AQUACISE")));
        addLesson(new Lesson(id++, 2, "ZUMBA", "Sunday", "Afternoon", getPrice("ZUMBA")));
        addLesson(new Lesson(id++, 2, "YOGA", "Sunday", "Evening", getPrice("YOGA")));

        addLesson(new Lesson(id++, 3, "BOX_FIT", "Saturday", "Morning", getPrice("BOX_FIT")));
        addLesson(new Lesson(id++, 3, "AQUACISE", "Saturday", "Afternoon", getPrice("AQUACISE")));
        addLesson(new Lesson(id++, 3, "AQUACISE", "Saturday", "Evening", getPrice("AQUACISE")));

        addLesson(new Lesson(id++, 3, "YOGA", "Sunday", "Morning", getPrice("YOGA")));
        addLesson(new Lesson(id++, 3, "BOX_FIT", "Sunday", "Afternoon", getPrice("BOX_FIT")));
        addLesson(new Lesson(id++, 3, "YOGA", "Sunday", "Evening", getPrice("YOGA")));

        addLesson(new Lesson(id++, 4, "ZUMBA", "Saturday", "Morning", getPrice("ZUMBA")));
        addLesson(new Lesson(id++, 4, "ZUMBA", "Saturday", "Afternoon", getPrice("ZUMBA")));
        addLesson(new Lesson(id++, 4, "BOX_FIT", "Saturday", "Evening", getPrice("BOX_FIT")));

        addLesson(new Lesson(id++, 4, "YOGA", "Sunday", "Morning", getPrice("YOGA")));
        addLesson(new Lesson(id++, 4, "BOX_FIT", "Sunday", "Afternoon", getPrice("BOX_FIT")));
        addLesson(new Lesson(id++, 4, "ZUMBA", "Sunday", "Evening", getPrice("ZUMBA")));

        addLesson(new Lesson(id++, 5, "AQUACISE", "Saturday", "Morning", getPrice("AQUACISE")));
        addLesson(new Lesson(id++, 5, "BOX_FIT", "Saturday", "Afternoon", getPrice("BOX_FIT")));
        addLesson(new Lesson(id++, 5, "YOGA", "Saturday", "Evening", getPrice("YOGA")));

        addLesson(new Lesson(id++, 5, "BOX_FIT", "Sunday", "Morning", getPrice("BOX_FIT")));
        addLesson(new Lesson(id++, 5, "ZUMBA", "Sunday", "Afternoon", getPrice("ZUMBA")));
        addLesson(new Lesson(id++, 5, "YOGA", "Sunday", "Evening", getPrice("YOGA")));

        addLesson(new Lesson(id++, 6, "AQUACISE", "Saturday", "Morning", getPrice("AQUACISE")));
        addLesson(new Lesson(id++, 6, "ZUMBA", "Saturday", "Afternoon", getPrice("ZUMBA")));
        addLesson(new Lesson(id++, 6, "AQUACISE", "Saturday", "Evening", getPrice("AQUACISE")));

        addLesson(new Lesson(id++, 6, "BOX_FIT", "Sunday", "Morning", getPrice("BOX_FIT")));
        addLesson(new Lesson(id++, 6, "BOX_FIT", "Sunday", "Afternoon", getPrice("BOX_FIT")));
        addLesson(new Lesson(id++, 6, "YOGA", "Sunday", "Evening", getPrice("YOGA")));

        addLesson(new Lesson(id++, 7, "AQUACISE", "Saturday", "Morning", getPrice("AQUACISE")));
        addLesson(new Lesson(id++, 7, "YOGA", "Saturday", "Afternoon", getPrice("YOGA")));
        addLesson(new Lesson(id++, 7, "ZUMBA", "Saturday", "Evening", getPrice("ZUMBA")));

        addLesson(new Lesson(id++, 7, "ZUMBA", "Sunday", "Morning", getPrice("ZUMBA")));
        addLesson(new Lesson(id++, 7, "BOX_FIT", "Sunday", "Afternoon", getPrice("BOX_FIT")));
        addLesson(new Lesson(id++, 7, "AQUACISE", "Sunday", "Evening", getPrice("AQUACISE")));

        addLesson(new Lesson(id++, 8, "ZUMBA", "Saturday", "Morning", getPrice("ZUMBA")));
        addLesson(new Lesson(id++, 8, "ZUMBA", "Saturday", "Afternoon", getPrice("ZUMBA")));
        addLesson(new Lesson(id++, 8, "BOX_FIT", "Saturday", "Evening", getPrice("BOX_FIT")));

        addLesson(new Lesson(id++, 8, "YOGA", "Sunday", "Morning", getPrice("YOGA")));
        addLesson(new Lesson(id++, 8, "ZUMBA", "Sunday", "Afternoon", getPrice("ZUMBA")));
        addLesson(new Lesson(id++, 8, "BOX_FIT", "Sunday", "Evening", getPrice("BOX_FIT")));
    }
}