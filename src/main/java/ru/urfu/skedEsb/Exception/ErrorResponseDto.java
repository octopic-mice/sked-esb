package ru.urfu.skedEsb.Exception;

import java.time.LocalDateTime;

public record ErrorResponseDto(
        String message,
        String detailedMessage,
        LocalDateTime errorTime
) {
    public ErrorResponseDto(String message, String detailedMessage) {
        this(message, detailedMessage, LocalDateTime.now());
    }
}

