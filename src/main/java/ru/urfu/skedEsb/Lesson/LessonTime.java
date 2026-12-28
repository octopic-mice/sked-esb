package ru.urfu.skedEsb.Lesson;

import lombok.Getter;

import java.time.LocalTime;

@Getter
public enum LessonTime {

    FIRST(1, "09:00", "10:30"),
    SECOND(2, "10:40", "12:10"),
    THIRD(3, "12:50", "14:20"),
    FOURTH(4, "14:30", "16:00"),
    FIFTH(5, "16:10", "17:40"),
    SIXTH(6,"16:10", "17:40");

    private final int number;
    private final LocalTime start;
    private final LocalTime end;

    LessonTime(int number, String start, String end) {
        this.number = number;
        this.start = LocalTime.parse(start);
        this.end = LocalTime.parse(end);
    }

    public static LessonTime byNumber(int number) {
        for (LessonTime lesson : values()) {
            if (lesson.number == number) {
                return lesson;
            }
        }

        throw new IllegalArgumentException(
                "Неизвестный номер пары: " + number
        );
    }
}