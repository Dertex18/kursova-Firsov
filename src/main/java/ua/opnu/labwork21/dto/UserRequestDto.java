package main.java.ua.opnu.labwork21.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Дані для реєстрації або оновлення профілю користувача")
public class UserRequestDto {

    @Schema(
            description = "Ім'я користувача",
            example = "Іван",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Ім'я не може бути порожнім")
    @Size(min = 2, max = 50, message = "Ім'я повинно містити від 2 до 50 символів")
    private String firstName;

    @Schema(
            description = "Прізвище користувача",
            example = "Петренко",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Прізвище не може бути порожнім")
    @Size(min = 2, max = 50, message = "Прізвище повинно містити від 2 до 50 символів")
    private String lastName;

    @Schema(
            description = "Електронна адреса користувача. Є унікальним ідентифікатором у системі",
            example = "ivan.petrenko@example.com",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Email не може бути порожнім")
    @Email(message = "Email має невірний формат")
    private String email;

    @Schema(
            description = "Номер телефону. Необов'язковий. Формат: від 7 до 15 цифр, допускається '+' на початку",
            example = "+380501234567"
    )
    @Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "Номер телефону має невірний формат")
    private String phone;

    public UserRequestDto() {}
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
