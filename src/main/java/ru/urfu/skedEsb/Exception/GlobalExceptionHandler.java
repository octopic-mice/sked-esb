package ru.urfu.skedEsb.Exception;

import jakarta.persistence.EntityNotFoundException;
import org.jspecify.annotations.Nullable;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @Override
    protected ResponseEntity<Object> createResponseEntity(
            @Nullable Object body, HttpHeaders headers, HttpStatusCode statusCode, WebRequest request
    ) {
        ErrorResponseDto error;
        if (statusCode.is5xxServerError()) {
            error = internalServerError();
        } else if (body instanceof ProblemDetail problem) {
            error = new ErrorResponseDto(problem.getTitle(), problem.getDetail());
        } else {
            error = new ErrorResponseDto("Request processing error", "Не удалось обработать запрос");
        }
        return new ResponseEntity<>(error, headers, statusCode);
    }

    @ExceptionHandler(InvalidDateRangeException.class)
    public ResponseEntity<ErrorResponseDto> handleInvalidDateRange(InvalidDateRangeException ex) {
        return ResponseEntity.badRequest()
                .body(new ErrorResponseDto("Bad Request", ex.getMessage()));
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleEntityNotFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponseDto("Entity not found", "Запрошенная запись не найдена"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleUnexpectedException(Exception ex) {
        logger.error("Непредвиденная ошибка при обработке запроса", ex);
        return ResponseEntity.internalServerError().body(internalServerError());
    }

    private static ErrorResponseDto internalServerError() {
        return new ErrorResponseDto("Internal server error", "Произошла внутренняя ошибка сервера");
    }
}

