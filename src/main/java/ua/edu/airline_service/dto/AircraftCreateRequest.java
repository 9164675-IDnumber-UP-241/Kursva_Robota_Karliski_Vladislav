package ua.edu.airline_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Schema(description = "Запит на додавання нового літака до флоту")
public record AircraftCreateRequest(
        @NotBlank(message = "model обов’язкове")
        @Size(min = 2, max = 150, message = "Довжина від 2 до 150 символів")
        @Schema(description = "Модель літака", example = "Boeing 737-800", requiredMode = Schema.RequiredMode.REQUIRED)
        String model,

        @Positive(message = "capacity повинно бути додатним числом")
        @Schema(description = "Пасажиромісткість судна", example = "189", requiredMode = Schema.RequiredMode.REQUIRED)
        Integer capacity,

        @NotBlank(message = "manufacturer обов’язкове")
        @Size(min = 2, max = 150, message = "Довжина від 2 до 150 символів")
        @Schema(description = "Компанія-виробник літака", example = "Boeing", requiredMode = Schema.RequiredMode.REQUIRED)
        String manufacturer
) {}
