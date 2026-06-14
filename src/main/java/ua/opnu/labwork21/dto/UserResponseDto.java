package main.java.ua.opnu.labwork21.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Профіль користувача, що повертається сервером")
public class UserResponseDto {

    @Schema(description = "Унікальний ідентифікатор користувача", example = "1")
    private Long id;

    @Schema(description = "Ім'я користувача", example = "Іван")
    private String firstName;

    @Schema(description = "Прізвище користувача", example = "Петренко")
    private String lastName;

    @Schema(description = "Електронна адреса користувача", example = "ivan.petrenko@example.com")
    private String email;

    @Schema(description = "Номер телефону користувача", example = "+380501234567")
    private String phone;

    @Schema(description = "Повне ім'я — ім'я та прізвище через пробіл", example = "Іван Петренко")
    private String fullName;

    public UserResponseDto() {}
    public UserResponseDto(Long id, String firstName, String lastName, String email, String phone) {
        this.id = id; this.firstName = firstName; this.lastName = lastName;
        this.email = email; this.phone = phone;
        this.fullName = firstName + " " + lastName;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
}
