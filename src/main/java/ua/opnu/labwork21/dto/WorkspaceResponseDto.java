package main.java.ua.opnu.labwork21.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "Дані робочого місця, що повертаються сервером")
public class WorkspaceResponseDto {

    @Schema(description = "Унікальний ідентифікатор робочого місця", example = "5")
    private Long id;

    @Schema(description = "Назва робочого місця", example = "Переговорна кімната A")
    private String name;

    @Schema(description = "Номер поверху", example = "3")
    private Integer floor;

    @Schema(description = "Максимальна місткість (осіб)", example = "10")
    private Integer capacity;

    @Schema(description = "Ідентифікатор будівлі, до якої належить місце", example = "1")
    private Long buildingId;

    @Schema(description = "Назва будівлі, до якої належить місце", example = "Techno Hub Центр")
    private String buildingName;

    @Schema(description = "Список назв типів, прив'язаних до цього робочого місця", example = "[\"hot-desk\", \"з вікном\"]")
    private List<String> typeNames;

    public WorkspaceResponseDto() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getFloor() { return floor; }
    public void setFloor(Integer floor) { this.floor = floor; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Long getBuildingId() { return buildingId; }
    public void setBuildingId(Long buildingId) { this.buildingId = buildingId; }
    public String getBuildingName() { return buildingName; }
    public void setBuildingName(String buildingName) { this.buildingName = buildingName; }
    public List<String> getTypeNames() { return typeNames; }
    public void setTypeNames(List<String> typeNames) { this.typeNames = typeNames; }
}
