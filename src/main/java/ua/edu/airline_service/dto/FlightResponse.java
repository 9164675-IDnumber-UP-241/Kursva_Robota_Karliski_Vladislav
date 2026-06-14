package ua.edu.airline_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "Модель відповіді з даними авіарейсу")
public record FlightResponse(
        @Schema(description = "Унікальний ідентифікатор рейсу", example = "10")
        Long id,
        @Schema(description = "Номер рейсу", example = "PS-123")
        String flightNumber,
        @Schema(description = "Місто відправлення", example = "Одеса")
        String departureCity,
        @Schema(description = "Місто призначення", example = "Лондон")
        String arrivalCity,
        @Schema(description = "Дата та час вильоту", example = "2026-08-12T15:30:00")
        LocalDateTime departureTime,
        @Schema(description = "Інформація про літак, який виконує рейс")
        AircraftResponse aircraft
) {}
