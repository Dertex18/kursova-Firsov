package main.java.ua.opnu.labwork21.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Структура відповіді сервера у разі виникнення помилки")
public class ErrorResponse {

    @Schema(description = "HTTP-код статусу помилки", example = "404")
    private int status;

    @Schema(description = "Коротка назва помилки", example = "Not Found")
    private String error;

    @Schema(description = "Детальний опис помилки", example = "Будівлю з ID 5 не знайдено")
    private String message;

    @Schema(description = "Час виникнення помилки на сервері", example = "2026-07-01T10:30:00")
    private LocalDateTime timestamp;

    @Schema(description = "Список деталей помилок валідації (заповнюється лише при HTTP 400 Validation Failed)",
            example = "[\"Поле 'name': Назва будівлі не може бути порожньою\"]")
    private List<String> details;

    public ErrorResponse() {}

    public ErrorResponse(int status, String error, String message) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public ErrorResponse(int status, String error, String message, List<String> details) {
        this(status, error, message);
        this.details = details;
    }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public List<String> getDetails() { return details; }
    public void setDetails(List<String> details) { this.details = details; }
}
