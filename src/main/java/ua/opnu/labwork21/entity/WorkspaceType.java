package main.java.ua.opnu.labwork21.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "workspace_types")
public class WorkspaceType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String description;

    @ManyToMany(mappedBy = "types")
    @JsonIgnore
    private List<Workspace> workspaces = new ArrayList<>();

    public WorkspaceType() {}

    public WorkspaceType(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<Workspace> getWorkspaces() { return workspaces; }
    public void setWorkspaces(List<Workspace> workspaces) { this.workspaces = workspaces; }
}
