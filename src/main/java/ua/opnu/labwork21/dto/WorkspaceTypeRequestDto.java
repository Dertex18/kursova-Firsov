package main.java.ua.opnu.labwork21.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Дані для створення нового типу робочого місця")
public class WorkspaceTypeRequestDto {

    @Schema(
            description = "Унікальна назва типу робочого місця",
            example = "Конференц-зал",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Назва типу не може бути порожньою")
    @Size(min = 2, max = 50, message = "Назва типу повинна містити від 2 до 50 символів")
    private String name;

    @Schema(
            description = "Детальний опис типу робочого місця (необов'язково, до 500 символів)",
            example = "Приміщення для проведення зустрічей та презентацій, обладнане проєктором та конференц-системою"
    )
    @Size(max = 500, message = "Опис не може перевищувати 500 символів")
    private String description;

    public WorkspaceTypeRequestDto() {}
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
