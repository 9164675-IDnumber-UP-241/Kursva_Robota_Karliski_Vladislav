package ua.edu.airline_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Модель відповіді з даними класу місця")
public record SeatClassResponse(
        @Schema(description = "Унікальний ідентифікатор класу місця", example = "3")
        Long id,
        @Schema(description = "Назва класу комфорту", example = "Business")
        String name,
        @Schema(description = "Опис тарифних умов або коефіцієнта ціни", example = "Тарифний коефіцієнт: 1.5")
        String description
) {}
