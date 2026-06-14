package ua.edu.airline_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Модель відповіді для оформленого бронювання")
public record BookingResponse(
        @Schema(description = "Унікальний ідентифікатор бронювання", example = "105")
        Long id,
        @Schema(description = "Дата та час здійснення бронювання", example = "2026-06-05T17:45:00")
        LocalDateTime bookingDate,
        @Schema(description = "Поточний статус бронювання", example = "CONFIRMED")
        String status,
        @Schema(description = "Дані пасажира, на якого оформлено бронювання")
        PassengerResponse passenger,
        @Schema(description = "Список заброньованих рейсів")
        List<FlightResponse> flights
) {}
