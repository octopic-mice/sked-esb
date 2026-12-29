package ru.urfu.skedEsb.TimeTable;

import org.springframework.stereotype.Service;
import ru.urfu.skedEsb.Exception.InvalidDateRangeException;
import ru.urfu.skedEsb.Lesson.LessonDto;
import ru.urfu.skedEsb.Lesson.LessonType;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class TimeTableService {

    private static final String GROUP_ONE = "undigr00000000000000000000000001";
    private static final String GROUP_TWO = "undigr00000000000000000000000002";
    private static final LocalDate MONDAY = LocalDate.of(2026, 12, 28);
    private static final LocalDate TUESDAY = LocalDate.of(2026, 12, 29);

    private final List<LessonDto> lessonDtos = List.of(
            lesson(GROUP_ONE, MONDAY, 1, "Математический анализ",
                    LessonType.LECT, "А-201", "Иванова А. В."),
            lesson(GROUP_ONE, MONDAY, 2, "Программирование",
                    LessonType.LAB, "Б-305", "Петров Д. С.", "1"),
            lesson(GROUP_ONE, TUESDAY, 3, "Английский язык",
                    LessonType.SEMI, "А-104", "Смирнова Е. М.", "1", "2"),
            lesson(GROUP_TWO, MONDAY, 2, "Физика",
                    LessonType.LECT, "А-302", "Соколов П. Н."),
            lesson(GROUP_TWO, MONDAY, 3, "Базы данных",
                    LessonType.LAB, "Б-210", "Кузнецова М. А.", "2"),
            lesson(GROUP_TWO, TUESDAY, 1, "Дискретная математика",
                    LessonType.SEMI, "А-208", "Волков И. О.")
    );

    TimeTableDto getTimeTableByGroupIdAndDate(String groupId, LocalDate from, LocalDate to) {
        if (from.isAfter(to)) {
            throw new InvalidDateRangeException();
        }
        TimeTableDto timetable = new TimeTableDto();

        timetable.lessons = lessonDtos.stream()
                .filter(lessonDto -> lessonDto.getGroup().equals(groupId))
                .filter(lessonDto -> !lessonDto.getDate().isBefore(from)
                        && !lessonDto.getDate().isAfter(to))
                .toList();

        return timetable;
    }

    private static LessonDto lesson(
            String groupId, LocalDate date, int number, String name,
            LessonType type, String location, String teacher, String... subgroups
    ) {
        return LessonDto.builder()
                .id(UUID.randomUUID())
                .name(name)
                .group(groupId)
                .subgroups(List.of(subgroups))
                .lessonType(type)
                .location(location)
                .teacher(teacher)
                .lessonNumber(number)
                .date(date)
                .build();
    }
}
