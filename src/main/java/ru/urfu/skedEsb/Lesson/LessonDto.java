package ru.urfu.skedEsb.Lesson;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;


@Getter
@Setter
@Builder
public class LessonDto {

    private UUID id;

    private String name;

    private String group;

    private List<String> subgroups;

    private LessonType lessonType;

    private String location;

    private String teacher;

    private int lessonNumber;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    @JsonFormat(pattern = "HH:mm")
    public LocalTime getStartTime() {
        return LessonTime.byNumber(lessonNumber).getStart();
    }

    @JsonFormat(pattern = "HH:mm")
    public LocalTime getEndTime() {
        return LessonTime.byNumber(lessonNumber).getEnd();
    }

    public DayOfWeek getDayOfWeek() {
        return date.getDayOfWeek();
    }
}
