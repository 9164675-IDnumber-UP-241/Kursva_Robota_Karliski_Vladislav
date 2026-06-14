package ua.edu.airline_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Запит на реєстрацію нового пасажира")
public record PassengerCreateRequest(
        @NotBlank(message = "Ім'я обов’язкове")
        @Size(min = 2, max = 50, message = "Довжина від 2 до 50 символів")
        @Schema(description = "Ім'я пасажира", example = "Влад", requiredMode = Schema.RequiredMode.REQUIRED)
        String firstName,

        @NotBlank(message = "Прізвище обов’язкове")
        @Size(min = 2, max = 50, message = "Довжина від 2 до 50 символів")
        @Schema(description = "Прізвище пасажира", example = "Шевченко", requiredMode = Schema.RequiredMode.REQUIRED)
        String lastName,

        @NotBlank(message = "Email обов’язкове")
        @Email(message = "Має відповідати формату email")
        @Size(max = 100, message = "Максимальна довжина 100 символів")
        @Schema(description = "Електронна пошта", example = "vlad.shevchenko@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
        String email,

        @NotBlank(message = "PassportNumber обов’язкове")
        @Size(min = 2, max = 30, message = "Довжина від 2 до 30 символів")
        @Schema(description = "Серія та номер паспорта", example = "АА123456", requiredMode = Schema.RequiredMode.REQUIRED)
        String passportNumber
)  {}