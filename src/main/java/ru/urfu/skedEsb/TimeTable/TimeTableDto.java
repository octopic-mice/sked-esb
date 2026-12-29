package ru.urfu.skedEsb.TimeTable;

import lombok.Getter;
import lombok.Setter;
import ru.urfu.skedEsb.Lesson.LessonDto;

import java.util.List;

@Getter
@Setter
public class TimeTableDto {

    List<LessonDto> lessons;
}
