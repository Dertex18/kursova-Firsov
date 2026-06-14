package main.java.ua.opnu.labwork21.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Дані будівлі, що повертаються сервером")
public class BuildingResponseDto {

    @Schema(description = "Унікальний ідентифікатор будівлі", example = "1")
    private Long id;

    @Schema(description = "Назва будівлі", example = "Techno Hub Центр")
    private String name;

    @Schema(description = "Місто розташування", example = "Одеса")
    private String city;

    @Schema(description = "Повна адреса будівлі", example = "вул. Дерибасівська, 1")
    private String address;

    @Schema(description = "Кількість робочих місць у цій будівлі", example = "42")
    private int workspaceCount;

    public BuildingResponseDto() {}
    public BuildingResponseDto(Long id, String name, String city, String address, int workspaceCount) {
        this.id = id; this.name = name; this.city = city;
        this.address = address; this.workspaceCount = workspaceCount;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public int getWorkspaceCount() { return workspaceCount; }
    public void setWorkspaceCount(int workspaceCount) { this.workspaceCount = workspaceCount; }
}
