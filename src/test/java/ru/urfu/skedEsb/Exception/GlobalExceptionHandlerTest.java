package ru.urfu.skedEsb.Exception;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.stream.Stream;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GlobalExceptionHandlerTest {

    @Test
    void hidesPersistenceDetailsWhenEntityIsMissing() throws Exception {
        mockMvcThrowing(new EntityNotFoundException("InternalEntity id=42"))
                .perform(get("/test-error"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Entity not found"))
                .andExpect(jsonPath("$.detailedMessage").value("Запрошенная запись не найдена"))
                .andExpect(jsonPath("$.errorTime").isNotEmpty());
    }

    @ParameterizedTest
    @MethodSource("serverErrors")
    void hidesInternalDetailsAndKeepsServerErrorStatus(RuntimeException failure) throws Exception {
        mockMvcThrowing(failure)
                .perform(get("/test-error"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.message").value("Internal server error"))
                .andExpect(jsonPath("$.detailedMessage").value("Произошла внутренняя ошибка сервера"))
                .andExpect(jsonPath("$.errorTime").isNotEmpty());
    }

    static Stream<RuntimeException> serverErrors() {
        return Stream.of(
                new IllegalArgumentException("Неизвестный номер пары: 42"),
                new IllegalStateException("Internal state"),
                new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "SQL error")
        );
    }

    private static MockMvc mockMvcThrowing(RuntimeException failure) {
        return MockMvcBuilders.standaloneSetup(new FailingController(failure))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @RestController
    private record FailingController(RuntimeException failure) {
        @GetMapping("/test-error")
        public void fail() {
            throw failure;
        }
    }
}
