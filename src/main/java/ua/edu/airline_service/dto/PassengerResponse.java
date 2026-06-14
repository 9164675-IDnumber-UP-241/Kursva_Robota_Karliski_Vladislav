package ua.edu.airline_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Модель відповіді з даними пасажира")
public record PassengerResponse(
        @Schema(description = "Унікальний ідентифікатор пасажира", example = "1")
        Long id,
        @Schema(description = "Ім'я пасажира", example = "Влад")
        String firstName,
        @Schema(description = "Прізвище пасажира", example = "Шевченко")
        String lastName,
        @Schema(description = "Електронна пошта", example = "vlad.shevchenko@example.com")
        String email,
        @Schema(description = "Серія та номер паспорта", example = "АА123456")
        String passportNumber
) {}