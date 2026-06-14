package ua.edu.airline_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Модель відповіді з технічними даними літака")
public record AircraftResponse(
        @Schema(description = "Унікальний ідентифікатор літака в БД", example = "2")
        Long id,
        @Schema(description = "Модель літака", example = "Boeing 737-800")
        String model,
        @Schema(description = "Пасажиромісткість судна", example = "189")
        Integer capacity,
        @Schema(description = "Компанія-виробник літака", example = "Boeing")
        String manufacturer
) {}
