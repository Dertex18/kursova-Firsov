package main.java.ua.opnu.labwork21.service;

import ua.opnu.labwork21.dto.*;
import ua.opnu.labwork21.entity.Building;
import ua.opnu.labwork21.entity.Workspace;
import ua.opnu.labwork21.exception.EntityNotFoundException;
import ua.opnu.labwork21.repository.BuildingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BuildingService {

    private final BuildingRepository buildingRepository;

    public BuildingService(BuildingRepository buildingRepository) {
        this.buildingRepository = buildingRepository;
    }

    public List<BuildingResponseDto> findAll() {
        return buildingRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public BuildingResponseDto findById(Long id) {
        return toDto(getOrThrow(id));
    }

    public BuildingResponseDto save(BuildingRequestDto dto) {
        Building building = new Building();
        building.setName(dto.getName());
        building.setCity(dto.getCity());
        building.setAddress(dto.getAddress());
        return toDto(buildingRepository.save(building));
    }

    public BuildingResponseDto update(Long id, BuildingRequestDto dto) {
        Building existing = getOrThrow(id);
        existing.setName(dto.getName());
        existing.setCity(dto.getCity());
        existing.setAddress(dto.getAddress());
        return toDto(buildingRepository.save(existing));
    }

    public void delete(Long id) {
        getOrThrow(id);
        buildingRepository.deleteById(id);
    }

    public List<WorkspaceResponseDto> getWorkspaces(Long id) {
        return getOrThrow(id).getWorkspaces().stream()
                .map(this::workspaceToDto)
                .collect(Collectors.toList());
    }

    private Building getOrThrow(Long id) {
        return buildingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Building", id));
    }

    private BuildingResponseDto toDto(Building b) {
        return new BuildingResponseDto(b.getId(), b.getName(), b.getCity(), b.getAddress(),
                b.getWorkspaces().size());
    }

    private WorkspaceResponseDto workspaceToDto(Workspace w) {
        WorkspaceResponseDto dto = new WorkspaceResponseDto();
        dto.setId(w.getId());
        dto.setName(w.getName());
        dto.setFloor(w.getFloor());
        dto.setCapacity(w.getCapacity());
        return dto;
    }
}
