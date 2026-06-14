package ua.edu.airline_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Запит на оновлення параметрів класу місця")
public record SeatClassUpdateRequest(
        @NotBlank(message = "name обов'язкове")
        @Size(min = 2, max = 150, message = "Довжина від 2 до 150 символів")
        @Schema(description = "Назва класу комфорту салону літака", example = "Business")
        String name,

        @NotBlank(message = "description обов'язкове")
        @Size(min = 10, max = 2000, message = "Довжина від 10 до 2000 символів")
        @Schema(description = "Опис тарифних умов або характеристик класу", example = "Розширені сидіння, пріоритетна посадка, харчування включено")
        String description
) {}