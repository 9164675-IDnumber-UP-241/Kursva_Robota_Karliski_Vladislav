package ua.edu.airline_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Запит на створення нового бронювання")
public record BookingCreateRequest(
        @NotNull(message = "ID пасажира обов'язкове")
        @Schema(description = "Ідентифікатор існуючого пасажира", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
        Long passengerId,

        @NotNull(message = "ID рейсу обов'язкове")
        @Schema(description = "Ідентифікатор існуючого авіарейсу", example = "10", requiredMode = Schema.RequiredMode.REQUIRED)
        Long flightId,

        @NotBlank(message = "Номер місця обов’язковий")
        @Size(min = 2, max = 10, message = "Довжина від 2 до 10 символів")
        @Schema(description = "Бажане пасажирське місце в салоні", example = "12A", requiredMode = Schema.RequiredMode.REQUIRED)
        String seatNumber
) {}
