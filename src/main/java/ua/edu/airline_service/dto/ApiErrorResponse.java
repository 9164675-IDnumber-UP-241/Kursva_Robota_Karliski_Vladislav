package ua.edu.airline_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.Map;

@Schema(description = "Уніфікована модель відповіді сервера у разі виникнення помилки")
public record ApiErrorResponse(
        @Schema(description = "Мітка часу виникнення помилки", example = "2026-06-05T16:00:00")
        LocalDateTime timestamp,

        @Schema(description = "HTTP статус-код помилки", example = "400")
        int status,

        @Schema(description = "Короткий опис типу HTTP-помилки", example = "Bad Request")
        String error,

        @Schema(description = "Загальне повідомлення про помилку", example = "Помилка валідації вхідних даних")
        String message,

        @Schema(description = "URL запиту, під час якого виникла помилка", example = "/passengers")
        String path,

        @Schema(description = "Деталізована мапа помилок валідації полів (null для не-валідаційних помилок)",
                example = "{\"email\": \"Некоректний формат email\", \"firstName\": \"Ім'я не може бути порожнім\"}")
        Map<String, String> errors
) {}
