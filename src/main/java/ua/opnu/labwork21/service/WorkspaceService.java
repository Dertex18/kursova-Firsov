package main.java.ua.opnu.labwork21.service;

import ua.opnu.labwork21.dto.*;
import ua.opnu.labwork21.entity.*;
import ua.opnu.labwork21.exception.EntityNotFoundException;
import ua.opnu.labwork21.exception.ValidationException;
import ua.opnu.labwork21.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkspaceService {

    private final WorkspaceRepository workspaceRepository;
    private final BuildingRepository buildingRepository;
    private final WorkspaceTypeRepository workspaceTypeRepository;

    public WorkspaceService(WorkspaceRepository workspaceRepository,
                            BuildingRepository buildingRepository,
                            WorkspaceTypeRepository workspaceTypeRepository) {
        this.workspaceRepository = workspaceRepository;
        this.buildingRepository = buildingRepository;
        this.workspaceTypeRepository = workspaceTypeRepository;
    }

    public List<WorkspaceResponseDto> findAll() {
        return workspaceRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public WorkspaceResponseDto findById(Long id) {
        return toDto(getOrThrow(id));
    }

    public WorkspaceResponseDto save(WorkspaceRequestDto dto) {
        Building building = buildingRepository.findById(dto.getBuildingId())
                .orElseThrow(() -> new EntityNotFoundException("Building", dto.getBuildingId()));
        Workspace workspace = new Workspace();
        workspace.setName(dto.getName());
        workspace.setFloor(dto.getFloor());
        workspace.setCapacity(dto.getCapacity());
        workspace.setBuilding(building);
        return toDto(workspaceRepository.save(workspace));
    }

    public WorkspaceResponseDto update(Long id, WorkspaceRequestDto dto) {
        Workspace existing = getOrThrow(id);
        existing.setName(dto.getName());
        existing.setFloor(dto.getFloor());
        existing.setCapacity(dto.getCapacity());
        return toDto(workspaceRepository.save(existing));
    }

    public void delete(Long id) {
        getOrThrow(id);
        workspaceRepository.deleteById(id);
    }

    public List<WorkspaceResponseDto> findByBuilding(Long buildingId) {
        if (!buildingRepository.existsById(buildingId)) {
            throw new EntityNotFoundException("Building", buildingId);
        }
        return workspaceRepository.findByBuildingId(buildingId).stream()
                .map(this::toDto).collect(Collectors.toList());
    }

    public WorkspaceResponseDto addType(Long workspaceId, Long typeId) {
        Workspace workspace = getOrThrow(workspaceId);
        WorkspaceType type = workspaceTypeRepository.findById(typeId)
                .orElseThrow(() -> new EntityNotFoundException("WorkspaceType", typeId));
        if (workspace.getTypes().stream().anyMatch(t -> t.getId().equals(typeId))) {
            throw new ValidationException("Тип з id " + typeId + " вже додано до цього робочого місця");
        }
        workspace.getTypes().add(type);
        return toDto(workspaceRepository.save(workspace));
    }

    public WorkspaceResponseDto removeType(Long workspaceId, Long typeId) {
        Workspace workspace = getOrThrow(workspaceId);
        workspace.getTypes().removeIf(t -> t.getId().equals(typeId));
        return toDto(workspaceRepository.save(workspace));
    }

    private Workspace getOrThrow(Long id) {
        return workspaceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Workspace", id));
    }

    private WorkspaceResponseDto toDto(Workspace w) {
        WorkspaceResponseDto dto = new WorkspaceResponseDto();
        dto.setId(w.getId());
        dto.setName(w.getName());
        dto.setFloor(w.getFloor());
        dto.setCapacity(w.getCapacity());
        if (w.getBuilding() != null) {
            dto.setBuildingId(w.getBuilding().getId());
            dto.setBuildingName(w.getBuilding().getName());
        }
        dto.setTypeNames(w.getTypes().stream()
                .map(WorkspaceType::getName).collect(Collectors.toList()));
        return dto;
    }
}
