package main.java.ua.opnu.labwork21.service;

import ua.opnu.labwork21.dto.*;
import ua.opnu.labwork21.entity.WorkspaceType;
import ua.opnu.labwork21.exception.EntityNotFoundException;
import ua.opnu.labwork21.repository.WorkspaceTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkspaceTypeService {

    private final WorkspaceTypeRepository workspaceTypeRepository;

    public WorkspaceTypeService(WorkspaceTypeRepository workspaceTypeRepository) {
        this.workspaceTypeRepository = workspaceTypeRepository;
    }

    public List<WorkspaceTypeResponseDto> findAll() {
        return workspaceTypeRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public WorkspaceTypeResponseDto findById(Long id) {
        return toDto(getOrThrow(id));
    }

    public WorkspaceTypeResponseDto save(WorkspaceTypeRequestDto dto) {
        WorkspaceType type = new WorkspaceType();
        type.setName(dto.getName());
        type.setDescription(dto.getDescription());
        return toDto(workspaceTypeRepository.save(type));
    }

    public void delete(Long id) {
        getOrThrow(id);
        workspaceTypeRepository.deleteById(id);
    }

    public WorkspaceType getEntityOrThrow(Long id) {
        return getOrThrow(id);
    }

    private WorkspaceType getOrThrow(Long id) {
        return workspaceTypeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("WorkspaceType", id));
    }

    private WorkspaceTypeResponseDto toDto(WorkspaceType t) {
        return new WorkspaceTypeResponseDto(t.getId(), t.getName(), t.getDescription());
    }
}
