package main.java.ua.opnu.labwork21.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Дані для створення або оновлення будівлі")
public class BuildingRequestDto {

    @Schema(
            description = "Назва будівлі. Має бути унікальною в межах одного міста",
            example = "Techno Hub Центр",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Назва будівлі не може бути порожньою")
    @Size(min = 2, max = 100, message = "Назва будівлі повинна містити від 2 до 100 символів")
    private String name;

    @Schema(
            description = "Місто, в якому розташована будівля",
            example = "Одеса",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Місто не може бути порожнім")
    @Size(min = 2, max = 100, message = "Назва міста повинна містити від 2 до 100 символів")
    private String city;

    @Schema(
            description = "Повна поштова адреса будівлі",
            example = "вул. Дерибасівська, 1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Адреса не може бути порожньою")
    @Size(min = 5, max = 200, message = "Адреса повинна містити від 5 до 200 символів")
    private String address;

    public BuildingRequestDto() {}
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
