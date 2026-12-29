package ru.urfu.skedEsb.Lesson;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalTime;

@Getter
@RequiredArgsConstructor
public enum LessonTime {

    FIRST(1, LocalTime.of(9, 0), LocalTime.of(10, 30)),
    SECOND(2, LocalTime.of(10, 40), LocalTime.of(12, 10)),
    THIRD(3, LocalTime.of(12, 50), LocalTime.of(14, 20)),
    FOURTH(4, LocalTime.of(14, 30), LocalTime.of(16, 0)),
    FIFTH(5, LocalTime.of(16, 10), LocalTime.of(17, 40)),
    SIXTH(6, LocalTime.of(16, 10), LocalTime.of(17, 40));

    private final int number;
    private final LocalTime start;
    private final LocalTime end;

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
