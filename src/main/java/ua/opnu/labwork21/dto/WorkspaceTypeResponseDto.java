package main.java.ua.opnu.labwork21.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Тип робочого місця, що повертається сервером")
public class WorkspaceTypeResponseDto {

    @Schema(description = "Унікальний ідентифікатор типу", example = "1")
    private Long id;

    @Schema(description = "Назва типу робочого місця", example = "Конференц-зал")
    private String name;

    @Schema(description = "Опис типу робочого місця", example = "Приміщення для проведення зустрічей та презентацій, обладнане проєктором та конференц-системою")
    private String description;

    public WorkspaceTypeResponseDto() {}
    public WorkspaceTypeResponseDto(Long id, String name, String description) {
        this.id = id; this.name = name; this.description = description;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
