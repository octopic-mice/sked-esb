package ru.urfu.skedEsb.TimeTable;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.util.LinkedMultiValueMap;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TimetableController.class)
@Import(TimeTableService.class)
class TimetableControllerTest {

    private static final String ENDPOINT = "/api/v1/timetable";
    private static final String GROUP_ONE = "undigr00000000000000000000000001";
    private static final String GROUP_TWO = "undigr00000000000000000000000002";
    private static final String UNKNOWN_GROUP = "undigr00000000000000000000000003";
    private static final String MONDAY = "2026-12-28";
    private static final String TUESDAY = "2026-12-29";

    @Autowired
    private MockMvc mockMvc;

    @ParameterizedTest
    @ValueSource(strings = {GROUP_ONE, GROUP_TWO})
    void returnsOnlyLessonsForRequestedGroupAndDay(String groupId) throws Exception {
        mockMvc.perform(timetable(groupId, MONDAY, MONDAY))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.lessons", hasSize(2)))
                .andExpect(jsonPath("$.lessons[*].group", contains(groupId, groupId)))
                .andExpect(jsonPath("$.lessons[*].date", contains(MONDAY, MONDAY)));
    }

    @Test
    void returnsLessonDetailsWithFormattedTypeAndTimes() throws Exception {
        mockMvc.perform(timetable(GROUP_ONE, TUESDAY, TUESDAY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lessons", hasSize(1)))
                .andExpect(jsonPath("$.lessons[0].id").isNotEmpty())
                .andExpect(jsonPath("$.lessons[0].name").value("Английский язык"))
                .andExpect(jsonPath("$.lessons[0].group").value(GROUP_ONE))
                .andExpect(jsonPath("$.lessons[0].subgroups", contains("1", "2")))
                .andExpect(jsonPath("$.lessons[0].lessonType").value("практические занятия"))
                .andExpect(jsonPath("$.lessons[0].location").value("А-104"))
                .andExpect(jsonPath("$.lessons[0].teacher").value("Смирнова Е. М."))
                .andExpect(jsonPath("$.lessons[0].date").value(TUESDAY))
                .andExpect(jsonPath("$.lessons[0].dayOfWeek").value("TUESDAY"))
                .andExpect(jsonPath("$.lessons[0].lessonNumber").value(3))
                .andExpect(jsonPath("$.lessons[0].startTime").value("12:50"))
                .andExpect(jsonPath("$.lessons[0].endTime").value("14:20"));
    }

    @Test
    void includesBothEndsOfDateRange() throws Exception {
        mockMvc.perform(timetable(GROUP_ONE, MONDAY, TUESDAY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lessons", hasSize(3)))
                .andExpect(jsonPath("$.lessons[*].group", contains(GROUP_ONE, GROUP_ONE, GROUP_ONE)))
                .andExpect(jsonPath("$.lessons[*].date", containsInAnyOrder(MONDAY, MONDAY, TUESDAY)));
    }

    @Test
    void returnsEmptyListForDayWithoutLessons() throws Exception {
        mockMvc.perform(timetable(GROUP_ONE, "2026-12-30", "2026-12-30"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lessons", hasSize(0)));
    }

    @Test
    void returnsEmptyListForUnknownGroup() throws Exception {
        mockMvc.perform(timetable(UNKNOWN_GROUP, MONDAY, TUESDAY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lessons", hasSize(0)));
    }

    @Test
    void rejectsReversedDateRange() throws Exception {
        mockMvc.perform(timetable(GROUP_ONE, TUESDAY, MONDAY))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Bad Request"))
                .andExpect(jsonPath("$.detailedMessage").value("Дата начала не может быть позже даты окончания"))
                .andExpect(jsonPath("$.errorTime").isNotEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "123", "undigr0000000000000000000000000w"})
    void rejectsInvalidGroupId(String groupId) throws Exception {
        mockMvc.perform(timetable(groupId, MONDAY, TUESDAY))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detailedMessage").isNotEmpty());
    }

    @ParameterizedTest
    @CsvSource({"28.12.2026, 2026-12-29", "2026-12-28, 2026-12-32"})
    void rejectsInvalidDates(String from, String to) throws Exception {
        mockMvc.perform(timetable(GROUP_ONE, from, to))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detailedMessage").isNotEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"groupId", "from", "to"})
    void rejectsMissingParameter(String missingParameter) throws Exception {
        var params = new LinkedMultiValueMap<String, String>();
        params.add("groupId", GROUP_ONE);
        params.add("from", MONDAY);
        params.add("to", TUESDAY);
        params.remove(missingParameter);

        mockMvc.perform(get(ENDPOINT).params(params))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Bad Request"))
                .andExpect(jsonPath("$.detailedMessage", containsString(missingParameter)))
                .andExpect(jsonPath("$.errorTime").isNotEmpty());
    }

    @Test
    void preservesAllowedMethodsInErrorResponse() throws Exception {
        mockMvc.perform(post(ENDPOINT))
                .andExpect(status().isMethodNotAllowed())
                .andExpect(header().string(HttpHeaders.ALLOW, containsString("GET")))
                .andExpect(jsonPath("$.message").value("Method Not Allowed"))
                .andExpect(jsonPath("$.detailedMessage").isNotEmpty())
                .andExpect(jsonPath("$.errorTime").isNotEmpty());
    }

    private static MockHttpServletRequestBuilder timetable(String groupId, String from, String to) {
        return get(ENDPOINT)
                .param("groupId", groupId)
                .param("from", from)
                .param("to", to);
    }
}
