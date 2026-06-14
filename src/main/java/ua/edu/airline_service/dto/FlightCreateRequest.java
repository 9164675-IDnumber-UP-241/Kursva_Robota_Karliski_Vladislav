package ua.edu.airline_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Schema(description = "Запит на створення нового авіарейсу")
public record FlightCreateRequest(
        @NotBlank(message = "flightNumber обов’язкове")
        @Size(min = 2, max = 30, message = "Довжина від 2 до 30 символів")
        @Schema(description = "Номер авіарейсу", example = "PS-123", requiredMode = Schema.RequiredMode.REQUIRED)
        String flightNumber,

        @NotBlank(message = "departureCity обов’язкове")
        @Size(min = 2, max = 150, message = "Довжина від 2 до 150 символів")
        @Schema(description = "Місто відправлення", example = "Одеса", requiredMode = Schema.RequiredMode.REQUIRED)
        String departureCity,

        @NotBlank(message = "arrivalCity обов’язкове")
        @Size(min = 2, max = 150, message = "Довжина від 2 до 150 символів")
        @Schema(description = "Місто призначення", example = "Лондон", requiredMode = Schema.RequiredMode.REQUIRED)
        String arrivalCity,

        @NotNull(message = "departureTime обов’язкове")
        @Future(message = "Час вильоту має бути у майбутньому")
        @Schema(description = "Дата та час вильоту", example = "2026-08-12T15:30:00", requiredMode = Schema.RequiredMode.REQUIRED)
        LocalDateTime departureTime,

        @NotNull(message = "ID літака обов'язкове")
        @Schema(description = "Ідентифікатор літака", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
        Long aircraftId
) {}
